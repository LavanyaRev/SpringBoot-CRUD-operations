package com.example.eCommerce.project.controller;

import com.example.eCommerce.project.model.Product;
import com.example.eCommerce.project.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
//this class will accept requests regarding the products
@RestController
public class ProductController {
    @Autowired
    ProductService productService;

    //this will only accept the entire products and we cannot accept individual products just with iD number
    @GetMapping("/products")
    public List<Product> getProducts(){

        return productService.getProducts();
    }


    //we send the data in object format and it is auto converted to JSON
    @GetMapping("/products/{prodId}")
    public Product getProductByID(@PathVariable int prodId){
        return productService.getProductById(prodId);
    }

    @PostMapping("/products")
    public void addProduct(@RequestBody Product prod){
        System.out.println(prod);
        productService.addProduct(prod);
    }
    //the @requestbody, takes data from the user
    @PutMapping("/products")
    public void updateProduct(@RequestBody Product prod){
        productService.updateProduct(prod);
    }
    @DeleteMapping("/products/{prodId}")
    public void deleteProducts(@PathVariable int prodId){
        productService.deleteProduct(prodId);
    }

}
// the controller will only request and accept the respons- there should be no business logic
// if it needs data it is going to ask from the services
