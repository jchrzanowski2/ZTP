package com.example.laboratorium3.domain;

import javax.persistence.*;

@Entity
public class CartItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long productId;
    private int quantity;

    public CartItem(Long productId, int quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }

    public CartItem() {}

    public Long getProductId() {
        return productId;
    }

    public int getQuantity() {
        return this.quantity;
    }
    public Long getId() {
        return id;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public void setProductId(Long productId) {
        this.productId = productId;
    }
}