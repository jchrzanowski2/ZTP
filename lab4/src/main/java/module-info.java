module com.example.ecommerceapp {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.fasterxml.jackson.databind;

    requires java.net.http;

    opens com.example.ecommerceapp to javafx.fxml;
    opens com.example.ecommerceapp.views to javafx.fxml;
    opens com.example.ecommerceapp.models to com.fasterxml.jackson.databind;

    exports com.example.ecommerceapp;
}