package com.example.laboratorium3.application.commands;

import java.util.UUID;

public class RemoveProductFromCartCommand {
    private final UUID cartId;
    private final Long productId;
    private final int quantity;

    public RemoveProductFromCartCommand(UUID cartId, Long productId, int quantity) {
        this.cartId = cartId;
        this.productId = productId;
        this.quantity = quantity;
    }

    public UUID getCartId() { return cartId; }
    public Long getProductId() { return productId; }
    public int getQuantity() { return quantity; }
}