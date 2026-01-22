package com.lab.productapi.controller;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.*;
import com.lab.productapi.model.Product;
import com.lab.productapi.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    // CREATE: Receives a JSON and saves it
    @PostMapping
    public Product create(@RequestBody Product product) {
        return service.save(product);
    }

    // READ ALL: Returns a list of all products
    @GetMapping
    public List<Product> getAll() {
        return service.findAll();
    }
}
