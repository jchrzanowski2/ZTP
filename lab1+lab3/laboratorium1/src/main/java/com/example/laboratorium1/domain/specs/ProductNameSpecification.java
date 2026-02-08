package com.example.laboratorium1.domain.specs;

import com.example.laboratorium1.domain.Specification;
import com.example.laboratorium1.entity.Product;
import com.example.laboratorium1.exception.ValidationException;
import org.springframework.stereotype.Component;
import java.util.regex.Pattern;

@Component
public class ProductNameSpecification implements Specification<Product> {

    private static final Pattern NAME_PATTERN = Pattern.compile("^[a-zA-Z0-9]*$");

    @Override
    public void isSatisfiedBy(Product product) {
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            throw new ValidationException("Product name cannot be null or empty.");
        }
        if (product.getName().length() < 3 || product.getName().length() > 20) {
            throw new ValidationException("Product name must be between 3 and 20 characters.");
        }
        if (!NAME_PATTERN.matcher(product.getName()).matches()) {
            throw new ValidationException("Product name can only contain letters and numbers.");
        }
    }
}