package com.example.laboratorium3.application.queries;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class CartDetailsDto {
    private UUID cartId;
    private List<CartItemDto> items = new ArrayList<>();
    private double totalValue;

    public UUID getCartId() { return cartId; }
    public void setCartId(UUID cartId) { this.cartId = cartId; }
    public List<CartItemDto> getItems() { return items; }
    public void setItems(List<CartItemDto> items) { this.items = items; }
    public double getTotalValue() { return totalValue; }
    public void setTotalValue(double totalValue) { this.totalValue = totalValue; }
}