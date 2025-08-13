package com.coffeeshop.Menu.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Coffee_Table")
public class Products {
    @Id
    @Column(name = "id",length = 5,nullable = false,unique = true)
    private int id;
    @Column(name = "name",length = 30,nullable = false,unique = false)
    private String name;
    @Column(name = "price",nullable = false)
    private double price;

    public Products(){

    }
    public Products(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}

