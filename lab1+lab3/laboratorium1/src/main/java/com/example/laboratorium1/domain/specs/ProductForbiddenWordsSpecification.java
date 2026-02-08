package com.example.laboratorium1.domain.specs;

import com.example.laboratorium1.domain.Specification;
import com.example.laboratorium1.entity.ForbiddenWord;
import com.example.laboratorium1.entity.Product;
import com.example.laboratorium1.exception.ValidationException;
import com.example.laboratorium1.repository.ForbiddenWordRepository;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class ProductForbiddenWordsSpecification implements Specification<Product> {

    private final ForbiddenWordRepository forbiddenWordRepository;

    public ProductForbiddenWordsSpecification(ForbiddenWordRepository forbiddenWordRepository) {
        this.forbiddenWordRepository = forbiddenWordRepository;
    }

    @Override
    public void isSatisfiedBy(Product product) {
        List<ForbiddenWord> forbiddenWords = forbiddenWordRepository.findAll();
        String lowerCaseName = product.getName().toLowerCase();

        for (ForbiddenWord forbiddenWord : forbiddenWords) {
            if (lowerCaseName.contains(forbiddenWord.getWord().toLowerCase())) {
                throw new ValidationException("Product name contains a forbidden word: " + forbiddenWord.getWord());
            }
        }
    }
}