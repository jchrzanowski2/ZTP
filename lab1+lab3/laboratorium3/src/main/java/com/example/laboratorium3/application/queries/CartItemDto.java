package com.example.laboratorium3.application.queries;

public class CartItemDto {
    private Long productId;
    private String name;
    private int quantity;
    private double unitPrice;
    private double value;

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }
    public double getValue() { return value; }
    public void setValue(double value) { this.value = value; }
}