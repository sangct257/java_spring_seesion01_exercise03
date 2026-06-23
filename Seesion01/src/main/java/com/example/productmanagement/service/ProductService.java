package com.example.productmanagement.service;

import com.example.productmanagement.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private final List<Product> productList = new ArrayList<>();

    public ProductService() {
        productList.add(new Product(1, "Product 1", 100.0));
        productList.add(new Product(2, "Product 2", 200.0));
        productList.add(new Product(3, "Product 3", 300.0));
    }

    public List<Product> getAllProducts() {
        return productList;
    }
}
