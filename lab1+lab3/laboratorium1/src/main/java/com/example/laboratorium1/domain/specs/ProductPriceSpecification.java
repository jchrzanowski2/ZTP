package com.example.laboratorium1.domain.specs;

import com.example.laboratorium1.domain.Specification;
import com.example.laboratorium1.entity.Product;
import com.example.laboratorium1.exception.ValidationException;
import org.springframework.stereotype.Component;

@Component
public class ProductPriceSpecification implements Specification<Product> {

    @Override
    public void isSatisfiedBy(Product product) {
        if (product.getPrice() == null || product.getCategory() == null || product.getCategory().trim().isEmpty()) {
            throw new ValidationException("Price or category cannot be null or empty.");
        }
        boolean isValid = false;
        switch (product.getCategory().toLowerCase()) {
            case "electronics": isValid = product.getPrice() >= 50 && product.getPrice() <= 50000; break;
            case "books": isValid = product.getPrice() >= 5 && product.getPrice() <= 500; break;
            case "clothing": isValid = product.getPrice() >= 10 && product.getPrice() <= 5000; break;
            default: isValid = true;
        }
        if (!isValid) {
            throw new ValidationException("The price " + product.getPrice() + " is not valid for the category '" + product.getCategory() + "'.");
        }
    }
}