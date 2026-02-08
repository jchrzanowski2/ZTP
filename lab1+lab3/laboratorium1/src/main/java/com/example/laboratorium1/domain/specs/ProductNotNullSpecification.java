package com.example.laboratorium1.domain.specs;

import com.example.laboratorium1.domain.Specification;
import com.example.laboratorium1.entity.Product;
import org.springframework.stereotype.Component;
import com.example.laboratorium1.exception.ValidationException;

@Component
public class ProductNotNullSpecification implements Specification<Product> {

    @Override
    public void isSatisfiedBy(Product product) {
        if (product == null) {
            throw new ValidationException("Request body cannot be empty.");
        }
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            throw new ValidationException("Product name cannot be null or empty.");
        }
        if (product.getPrice() == null) {
            throw new ValidationException("Price cannot be null.");
        }
        if (product.getCategory() == null || product.getCategory().trim().isEmpty()) {
            throw new ValidationException("Category cannot be null or empty.");
        }
    }
}

