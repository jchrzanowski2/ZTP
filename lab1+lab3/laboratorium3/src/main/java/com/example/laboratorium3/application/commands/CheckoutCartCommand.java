package com.example.laboratorium3.application.commands;

import java.util.UUID;

public class CheckoutCartCommand {
    private UUID cartId;

    public CheckoutCartCommand(UUID cartId) {
        this.cartId = cartId;
    }

    public UUID getCartId() {
        return cartId;
    }
}
