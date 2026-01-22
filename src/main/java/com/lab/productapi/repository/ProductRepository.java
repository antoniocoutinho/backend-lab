package com.lab.productapi.repository;

import com.lab.productapi.model.Product;
import org.springframework.data.mongodb.repository.MongoRepository;



public interface ProductRepository extends MongoRepository<Product, String> { }
