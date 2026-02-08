package com.example.laboratorium3.infrastructure;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ProductServiceClient {
    private final RestTemplate restTemplate = new RestTemplate();
    private final String productServiceUrl;

    public ProductServiceClient(@Value("${product.service.url}") String productServiceUrl) {
        this.productServiceUrl = productServiceUrl;
    }

    public ProductDto getProductDetails(Long productId) {
        String url = productServiceUrl + "/products/" + productId;
        try {
            return restTemplate.getForObject(url, ProductDto.class);
        } catch (Exception e) {
            return null;
        }
    }
}