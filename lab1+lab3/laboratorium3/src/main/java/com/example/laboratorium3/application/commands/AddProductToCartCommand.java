package com.example.laboratorium3.application.commands;

import java.util.UUID;

public class AddProductToCartCommand {
    private UUID cartId;
    private Long productId;
    private int quantity;

    public AddProductToCartCommand(UUID cartId, Long productId, int quantity) {
        this.cartId = cartId;
        this.productId = productId;
        this.quantity = quantity;
    }

    public UUID getCartId() {
        return cartId;
    }

    public int getQuantity() {
        return quantity;
    }

    public Long getProductId() {
        return productId;
    }
}
