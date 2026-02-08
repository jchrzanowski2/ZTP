package com.example.laboratorium3.application.queries;

import java.util.UUID;

public class GetCartDetailsQuery {
    private UUID cartId;

    public GetCartDetailsQuery(UUID cartId) {
        this.cartId = cartId;
    }

    public UUID getCartId() {
        return cartId;
    }
}
