package com.example.ecommerceapp;

import com.example.ecommerceapp.views.ProductDetailsController;
import com.example.ecommerceapp.views.ProductListController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;

public class MainApp extends Application {
    private Stage primaryStage;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;
        primaryStage.setTitle("E-Commerce App");
        showProductListView();
    }

    public void showProductListView() {
        try {
            FXMLLoader loader = new FXMLLoader(MainApp.class.getResource("views/ProductListView.fxml"));
            Pane pane = loader.load();

            ProductListController controller = loader.getController();
            controller.setMainApp(this);

            Scene scene = new Scene(pane, 400, 600);
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void showProductDetailsView(long productId) {
        try {
            FXMLLoader loader = new FXMLLoader(MainApp.class.getResource("views/ProductDetailsView.fxml"));
            Pane pane = loader.load();

            ProductDetailsController controller = loader.getController();
            controller.setMainApp(this);
            controller.loadProduct(productId);

            Scene scene = new Scene(pane, 400, 300);
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch();
    }
}