package com.example.ecommerceapp.views;

import com.example.ecommerceapp.MainApp;
import com.example.ecommerceapp.models.ProductDto;
import com.example.ecommerceapp.viewmodels.ProductListViewModel;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.ProgressIndicator;

public class ProductListController {
    @FXML private ListView<ProductDto> productListView;
    @FXML private Label statusLabel;
    @FXML private ProgressIndicator loadingIndicator;

    private final ProductListViewModel viewModel = new ProductListViewModel();
    private MainApp mainApp;

    @FXML
    public void initialize() {
        statusLabel.textProperty().bind(viewModel.statusText);
        loadingIndicator.visibleProperty().bind(viewModel.isLoading);
        productListView.setItems(viewModel.products);

        productListView.setCellFactory(param -> new ListCell<>() {
            @Override
            protected void updateItem(ProductDto item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item.getName() + " - Price: " + item.getPrice());
                }
            }
        });

        productListView.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> {
                    if (newValue != null) {
                        mainApp.showProductDetailsView(newValue.getId());
                    }
                }
        );
    }

    public void setMainApp(MainApp mainApp) {
        this.mainApp = mainApp;
    }

    @FXML
    private void handleRefresh() {
        viewModel.loadProducts();
    }
}