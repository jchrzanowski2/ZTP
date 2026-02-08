package com.example.laboratorium1.service;

import com.example.laboratorium1.domain.Specification;
import com.example.laboratorium1.entity.Product;
import com.example.laboratorium1.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final List<Specification<Product>> specifications;

    public ProductService(ProductRepository productRepository, List<Specification<Product>> specifications) {
        this.productRepository = productRepository;
        this.specifications = specifications;
    }

    public Product validateAndSaveProduct(Product product) {
        specifications.forEach(spec -> spec.isSatisfiedBy(product));
        return productRepository.save(product);
    }

    public List<Product> getAllProducts() { return productRepository.findAll(); }
    public Optional<Product> getProductById(Long id) { return productRepository.findById(id); }
    public long countProductsByCategory(String category) { return productRepository.countByCategory(category); }
    public void deleteProduct(Long id) { productRepository.deleteById(id); }
    public boolean productExists(Long id) { return productRepository.existsById(id); }
}