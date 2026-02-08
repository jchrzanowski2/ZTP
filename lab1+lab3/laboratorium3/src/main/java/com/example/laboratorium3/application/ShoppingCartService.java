package com.example.laboratorium3.application;

import com.example.laboratorium3.application.commands.*;
import com.example.laboratorium3.application.queries.*;
import com.example.laboratorium3.domain.*;
import com.example.laboratorium3.infrastructure.*;
import org.springframework.stereotype.Service;
import javax.transaction.Transactional;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
public class ShoppingCartService {
    private final ShoppingCartRepository cartRepository;
    private final OrderRepository orderRepository;
    private final ProductServiceClient productServiceClient;

    public ShoppingCartService(ShoppingCartRepository cartRepository, OrderRepository orderRepository, ProductServiceClient productServiceClient) {
        this.cartRepository = cartRepository;
        this.orderRepository = orderRepository;
        this.productServiceClient = productServiceClient;
    }

    public UUID handleCreateCart(String userId) {
        ShoppingCart cart = new ShoppingCart(userId);
        cartRepository.save(cart);
        return cart.getId();
    }

    public void handleAddProductToCart(AddProductToCartCommand command) {
        ShoppingCart cart = cartRepository.findById(command.getCartId())
                .orElseThrow(() -> new RuntimeException("Cart with ID " + command.getCartId() + " not found."));

        Optional<CartItem> existingItemOpt = cart.getItems().stream()
                .filter(item -> item.getProductId().equals(command.getProductId()))
                .findFirst();

        if (existingItemOpt.isPresent()) {
            CartItem existingItem = existingItemOpt.get();
            existingItem.setQuantity(existingItem.getQuantity() + command.getQuantity());
        } else {
            CartItem newItem = new CartItem(command.getProductId(),command.getQuantity());
            cart.getItems().add(newItem);
        }

        cartRepository.save(cart);
    }

    public void handleCheckoutCart(CheckoutCartCommand command) {
        ShoppingCart cart = cartRepository.findById(command.getCartId()).orElseThrow();
        Order order = new Order(cart.getUserId());
        orderRepository.save(order);
        cartRepository.delete(cart);
    }


    public CartDetailsDto handleGetCartDetails(GetCartDetailsQuery query) {
        ShoppingCart cart = cartRepository.findById(query.getCartId())
                .orElseThrow(() -> new RuntimeException("Cart not found"));

        CartDetailsDto dto = new CartDetailsDto();
        dto.setCartId(cart.getId());
        double totalValue = 0;

        for (CartItem item : cart.getItems()) {
            ProductDto.ProductDetails productDetails = productServiceClient.getProductDetails(item.getProductId()).getProduct();

            if (productDetails != null) {
                CartItemDto itemDto = new CartItemDto();
                itemDto.setProductId(item.getProductId());
                itemDto.setQuantity(item.getQuantity());
                itemDto.setName(productDetails.getName());
                itemDto.setUnitPrice(productDetails.getPrice());
                itemDto.setValue(item.getQuantity() * productDetails.getPrice());

                totalValue += itemDto.getValue();
                dto.getItems().add(itemDto);
            }
        }
        dto.setTotalValue(totalValue);
        return dto;
    }
    public void handleRemoveProductFromCart(RemoveProductFromCartCommand command) {
        ShoppingCart cart = cartRepository.findById(command.getCartId())
                .orElseThrow(() -> new RuntimeException("Cart with ID " + command.getCartId() + " not found."));

        if (command.getQuantity() <= 0) {
            throw new IllegalArgumentException("Quantity to remove must be positive.");
        }

        CartItem itemToRemove = cart.findItemByProductId(command.getProductId())
                .orElseThrow(() -> new RuntimeException("Product with ID " + command.getProductId() + " not found in cart."));

        if (itemToRemove.getQuantity() <= command.getQuantity()) {
            cart.getItems().remove(itemToRemove);
        } else {
            itemToRemove.setQuantity(itemToRemove.getQuantity() - command.getQuantity());
        }

        cartRepository.save(cart);
    }
}