package com.coffeeshop.Menu.repository;


import com.coffeeshop.Menu.model.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

//@Repository
public interface ProductRepository extends JpaRepository<Products,Long> {

}
