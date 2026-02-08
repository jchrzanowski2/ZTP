package com.example.ecommerceapp.services;

import com.example.ecommerceapp.models.ProductDetailsResponseDto;
import com.example.ecommerceapp.models.ProductDto;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class ProductApiService {
    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final String baseUrl = "http://localhost:8080/api/v1/products";


    public List<ProductDto> getProducts() throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl))
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException("Failed to fetch products. Status code: " + response.statusCode());
        }

        String body = response.body();
        JavaType type = objectMapper.getTypeFactory().constructCollectionType(List.class, ProductDto.class);
        return objectMapper.readValue(body, type);
    }


    public ProductDetailsResponseDto getProductDetails(long productId) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "/" + productId))
                .build();

        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException("Failed to fetch product details. Status code: " + response.statusCode());
        }

        return objectMapper.readValue(response.body(), ProductDetailsResponseDto.class);
    }
}