package com.example.laboratorium3.infrastructure;


public class ProductDto {
    private ProductDetails product;

    public ProductDetails getProduct() {
        return product;
    }

    public static class ProductDetails {
        private String name;
        private int price;

        public String getName() {
            return name;
        }

        public int getPrice() {
            return this.price;
        }
    }
}