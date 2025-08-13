package com.coffeeshop.Menu.service;

import com.coffeeshop.Menu.model.Products;
import com.coffeeshop.Menu.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService{
    @Autowired
    private ProductRepository productRepository;
    @Override
    public List<Products> getAllProducts(){
        return productRepository.findAll();
    }
    @Override
    public void saveProduct(Products product){
        this.productRepository.save(product);
    }

}
