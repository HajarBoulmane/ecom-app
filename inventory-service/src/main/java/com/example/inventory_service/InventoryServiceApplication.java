package com.example.inventory_service;

import com.example.inventory_service.entities.Product;
import com.example.inventory_service.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InventoryServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner start(ProductRepository productRepository) {
        return args -> {
            productRepository.save(Product.builder().id("P01").name("Computer").price(3200).quantity(11).build());
            productRepository.save(Product.builder().id("P02").name("Printer").price(1200).quantity(10).build());
            productRepository.save(Product.builder().id("P03").name("Smartphone").price(4000).quantity(5).build());
        };
    }
}
