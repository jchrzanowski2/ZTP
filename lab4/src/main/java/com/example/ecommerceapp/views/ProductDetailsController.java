package com.example.ecommerceapp.views;

import com.example.ecommerceapp.MainApp;
import com.example.ecommerceapp.viewmodels.ProductDetailsViewModel;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ProductDetailsController {
    @FXML private Label nameLabel;
    @FXML private Label priceLabel;
    @FXML private Label categoryLabel;
    @FXML private Label availableInCategoryLabel;
    @FXML private Label statusLabel;

    private final ProductDetailsViewModel viewModel = new ProductDetailsViewModel();
    private MainApp mainApp;

    @FXML
    public void initialize() {
        statusLabel.textProperty().bind(viewModel.statusText);

        viewModel.productDetails.addListener((obs, oldDetails, newDetails) -> {
            if (newDetails != null && newDetails.getProduct() != null) {
                nameLabel.setText(newDetails.getProduct().getName());
                priceLabel.setText(String.format("%.2f", newDetails.getProduct().getPrice()));
                categoryLabel.setText(newDetails.getProduct().getCategory());
                availableInCategoryLabel.setText(String.valueOf(newDetails.getAvailableInCategory()));
            }
        });
    }

    public void loadProduct(long productId) {
        viewModel.loadProductDetails(productId);
    }

    public void setMainApp(MainApp mainApp) {
        this.mainApp = mainApp;
    }

    @FXML
    private void handleBack() {
        mainApp.showProductListView();
    }
}