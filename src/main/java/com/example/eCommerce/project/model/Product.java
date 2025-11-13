package com.example.eCommerce.project.model;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//this will represent the product
@Data
@AllArgsConstructor
@NoArgsConstructor   // generates default constructor

public class Product {
    private int prodId;
    private String prodName;
    private int price;
    //we can use lombok -
}
