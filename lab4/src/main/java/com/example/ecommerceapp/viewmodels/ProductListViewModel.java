package com.example.ecommerceapp.viewmodels;

import com.example.ecommerceapp.models.ProductDto;
import com.example.ecommerceapp.services.ProductApiService;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.concurrent.Task;

import java.util.List;

public class ProductListViewModel {
    private final ProductApiService apiService = new ProductApiService();

    public final ObservableList<ProductDto> products = FXCollections.observableArrayList();
    public final StringProperty statusText = new SimpleStringProperty();
    public final BooleanProperty isLoading = new SimpleBooleanProperty();

    public void loadProducts() {
        isLoading.set(true);
        statusText.set("Loading products...");
        products.clear();

        Task<List<ProductDto>> loadTask = new Task<>() {
            @Override
            protected List<ProductDto> call() throws Exception {
                return apiService.getProducts();
            }
        };

        loadTask.setOnSucceeded(event -> {
            List<ProductDto> productList = loadTask.getValue();
            products.setAll(productList);
            statusText.set("Loaded " + productList.size() + " products.");
            isLoading.set(false);
        });

        loadTask.setOnFailed(event -> {
            Throwable ex = loadTask.getException();
            statusText.set("Error: " + ex.getMessage());
            isLoading.set(false);
            ex.printStackTrace();
        });

        new Thread(loadTask).start();
    }
}