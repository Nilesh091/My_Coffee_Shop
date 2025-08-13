package com.coffeeshop.Menu.service;

import com.coffeeshop.Menu.model.Products;

import java.util.List;

public interface ProductService {
    List<Products> getAllProducts();
    void saveProduct(Products product);
}
