package com.example.ecommerceapp.viewmodels;

import com.example.ecommerceapp.models.ProductDetailsResponseDto;
import com.example.ecommerceapp.services.ProductApiService;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.concurrent.Task;

public class ProductDetailsViewModel {
    private final ProductApiService apiService = new ProductApiService();

    public final ObjectProperty<ProductDetailsResponseDto> productDetails = new SimpleObjectProperty<>();
    public final StringProperty statusText = new SimpleStringProperty();

    public void loadProductDetails(long productId) {
        statusText.set("Loading details for product " + productId + "...");
        productDetails.set(null);

        Task<ProductDetailsResponseDto> loadDetailsTask = new Task<>() {
            @Override
            protected ProductDetailsResponseDto call() throws Exception {
                return apiService.getProductDetails(productId);
            }
        };

        loadDetailsTask.setOnSucceeded(event -> {
            ProductDetailsResponseDto details = loadDetailsTask.getValue();
            if (details == null) {
                statusText.set("Product not found or failed to load.");
            } else {
                productDetails.set(details);
                statusText.set("Details loaded successfully.");
            }
        });

        loadDetailsTask.setOnFailed(event -> {
            Throwable ex = loadDetailsTask.getException();
            statusText.set("Error loading details: " + ex.getMessage());
            ex.printStackTrace();
        });

        new Thread(loadDetailsTask).start();
    }
}