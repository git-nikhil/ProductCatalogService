package com.myecomapp.productcatalogservice.controllers;

import com.myecomapp.productcatalogservice.dtos.FakeStoreProductDTO;
import com.myecomapp.productcatalogservice.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/products")
    public List<FakeStoreProductDTO> getAllProducts(){
        return productService.getAllProducts();
    }
}
