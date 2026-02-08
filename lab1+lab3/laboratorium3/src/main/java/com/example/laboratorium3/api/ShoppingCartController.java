package com.example.laboratorium3.api;

import com.example.laboratorium3.application.ShoppingCartService;
import com.example.laboratorium3.application.commands.AddProductToCartCommand;
import com.example.laboratorium3.application.commands.CheckoutCartCommand;
import com.example.laboratorium3.application.commands.RemoveProductFromCartCommand;
import com.example.laboratorium3.application.queries.CartDetailsDto;
import com.example.laboratorium3.application.queries.GetCartDetailsQuery;
import org.springframework.web.bind.annotation.*;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/carts")
public class ShoppingCartController {
    private final ShoppingCartService cartService;

    public ShoppingCartController(ShoppingCartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping
    public UUID createCart(@RequestBody CreateCartRequest request) {
        return cartService.handleCreateCart(request.getUserId());
    }

    @PostMapping("/{cartId}/items")
    public void addProductToCart(@PathVariable UUID cartId, @RequestBody AddProductRequest request) {
        AddProductToCartCommand command = new AddProductToCartCommand(cartId, request.getProductId(), request.getQuantity());
        cartService.handleAddProductToCart(command);
    }

    @PostMapping("/{cartId}/checkout")
    public void checkoutCart(@PathVariable UUID cartId) {
        CheckoutCartCommand command = new CheckoutCartCommand(cartId);
        cartService.handleCheckoutCart(command);
    }

    @GetMapping("/{cartId}")
    public CartDetailsDto getCartDetails(@PathVariable UUID cartId) {
        GetCartDetailsQuery query = new GetCartDetailsQuery(cartId);
        return cartService.handleGetCartDetails(query);
    }

    @DeleteMapping("/{cartId}/items")
    public void removeProductFromCart(@PathVariable UUID cartId, @RequestBody RemoveProductRequest request) {
        RemoveProductFromCartCommand command = new RemoveProductFromCartCommand(
                cartId,
                request.getProductId(),
                request.getQuantity()
        );
        cartService.handleRemoveProductFromCart(command);
    }
}