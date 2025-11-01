package com.example.reactivedemo.service;

import com.example.reactivedemo.model.Product;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

@Service
public class ProductService {

    private final Map<Long, Product> productDatabase = new HashMap<>();

    public ProductService() {
        // Initialize with sample data
        productDatabase.put(1L, new Product(1L, "Laptop", "High-performance laptop", 1200.00));
        productDatabase.put(2L, new Product(2L, "Smartphone", "Latest smartphone model", 800.00));
        productDatabase.put(3L, new Product(3L, "Headphones", "Noise-cancelling headphones", 250.00));
        productDatabase.put(4L, new Product(4L, "Tablet", "Portable tablet device", 500.00));
        productDatabase.put(5L, new Product(5L, "Smartwatch", "Fitness tracking smartwatch", 300.00));
    }

    // Flux: Returns multiple products (0 to N elements)
    public Flux<Product> getAllProducts() {
        return Flux.fromIterable(productDatabase.values());
    }

    // Mono: Returns single product (0 or 1 element)
    public Mono<Product> getProductById(Long id) {
        return Mono.justOrEmpty(productDatabase.get(id));
    }
}