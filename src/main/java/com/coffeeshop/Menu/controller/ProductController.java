package com.coffeeshop.Menu.controller;

import com.coffeeshop.Menu.model.Products;
import com.coffeeshop.Menu.service.ProductService;
import com.coffeeshop.Menu.service.ProductServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.Banner;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
//@RequestMapping("/products")
public class ProductController {
//    private ArrayList<Products> productsList = new ArrayList<>(List.of(
//            new Products(1, "Espresso", 2.50),
//            new Products(2, "Latte", 3.50),
//            new Products(3, "Croissant", 2.00),
//            new Products(4, "Chocolate Muffin", 2.25),
//            new Products(5, "Americano", 2.75)
//    ));
//
//    @RequestMapping("/") // This maps to the URL http://localhost:8080/products/
//    @ResponseBody
//    public String home() {
//        return "Welcome to the Coffee Shop!";
//
//    }
//    @RequestMapping("/list") // This maps to the URL http://localhost:8080/products/list
//    public String listProducts(Model productListModel) { // Model argument is used to pass data to the view
//        productListModel.addAttribute("products", productsList); // Add the productsList to the model
//        return "menu";  // This returns the view name, that is, the JSP file name
//    }
//
//
//
//    @RequestMapping("/list/details/{id}")
//    @ResponseBody
//    public String specificProduct(@PathVariable int id){
//        for(Products p:productsList){
//            if(p.getId()==id) {
//                return "id: " + p.getId() + "Product name: " + p.getName() + " Price: " + p.getPrice() + "<br>";
//            }
//        }
//        return "Not found";
//    }
//    @RequestMapping("/add")  // Maps to the URL http://localhost:8080/add
//    public String showProductForm(Model productAddFormModel) {
//        //productAddFormModel.addAttribute("product", new Products());  // Add a new product instance to the model
//        return "add_new_product";
//    }
//
//    @PostMapping("/addNewProduct")  // Handles the form submission
//    public String addProduct(Products product) {
//        productsList.add(product);  // Adds the submitted product to productsList
//        //System.out.println(productsList);  // Logs the updated product list
//        return "redirect:/products/list";  // Redirects back to the main product list view
//    }
    @Autowired
    private ProductService productService;
    @GetMapping("/")
    public String viewHomePage(Model model){
        model.addAttribute("listProducts",productService.getAllProducts());
        return "menu";
    }
    @GetMapping("/showNewProductForm")
    public String showNewProductForm(Model model){
        Products p=new Products();
        model.addAttribute("product",p);
        return "add_new_product";
    }
    @PostMapping("/saveProductcontroller")
    public String saveProducts(@ModelAttribute("product")Products product){
        productService.saveProduct(product);
        return "redirect:/";
    }
}