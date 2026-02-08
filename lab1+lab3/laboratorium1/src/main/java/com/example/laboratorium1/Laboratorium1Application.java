package com.example.laboratorium1;

import com.example.laboratorium1.entity.ForbiddenWord;
import com.example.laboratorium1.repository.ForbiddenWordRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Laboratorium1Application {

    public static void main(String[] args) {
        SpringApplication.run(Laboratorium1Application.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(ForbiddenWordRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(new ForbiddenWord("sale"));
                repository.save(new ForbiddenWord("promo"));
                repository.save(new ForbiddenWord("deal"));
            }
        };
    }
}