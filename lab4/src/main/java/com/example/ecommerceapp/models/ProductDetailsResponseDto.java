package com.example.ecommerceapp.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductDetailsResponseDto {
    private ProductDto product;

    @JsonProperty("available_in_category")
    private int availableInCategory;

    public ProductDetailsResponseDto(){}

    public ProductDto getProduct() {
        return product;
    }

    public void setProduct(ProductDto product) {
        this.product = product;
    }

    public int getAvailableInCategory() {
        return availableInCategory;
    }

    public void setAvailableInCategory(int availableInCategory) {
        this.availableInCategory = availableInCategory;
    }
}