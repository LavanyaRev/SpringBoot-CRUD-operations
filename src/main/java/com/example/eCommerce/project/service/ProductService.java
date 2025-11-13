package com.example.eCommerce.project.service;

import com.example.eCommerce.project.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
@Service
public class ProductService {
    //only usinf Arrays.asList makes the List immutable and thus new things cannot be added
    // new ArrayList<> makes it mutable
    List<Product> products = new ArrayList<>(Arrays.asList(
            new Product(101, "Iphone", 50000),
            new Product(102, "Samsung", 30000)));

    public List<Product> getProducts() {
        return products;

    }
    public Product getProductById(int prodId){
        return products.stream()
                .filter(p->p.getProdId() == prodId)
                .findFirst().orElse(new Product(100,"NO AWAILABLE ITEM",0));
    }
    public void addProduct(Product prod){
        products.add(prod);
    }

    public void updateProduct(Product prod) {
        int index=0;
        for (int i = 0; i<products.size(); i++){
            if(products.get(i).getProdId() == prod.getProdId()){
                index =i;
            }
        }
        products.set(index,prod);
    }
    public void deleteProduct(int prodId){
        int index =0;
        for (int i = 0; i<products.size(); i++){
            if(products.get(i).getProdId() == prodId){
                index = i;
            }
        }
        products.remove(index);
    }
}
