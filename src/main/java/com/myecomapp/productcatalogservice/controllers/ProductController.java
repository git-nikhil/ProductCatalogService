package com.myecomapp.productcatalogservice.controllers;

import com.myecomapp.productcatalogservice.dtos.FakeStoreProductDTO;
import com.myecomapp.productcatalogservice.services.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    public List<FakeStoreProductDTO> getAllProducts(){
        return productService.getAllProducts();
    }

    @GetMapping("/products/{productId}")
    public FakeStoreProductDTO getProductById(@PathVariable Long productId){
        return productService.getProductById(productId);
    }

    @PostMapping("/products")
    public FakeStoreProductDTO createProduct(@RequestBody FakeStoreProductDTO product){
        return productService.createProduct(product);
    }

    @PutMapping("/products/{productId}")
    public FakeStoreProductDTO updateProduct(@PathVariable Long productId,@RequestBody FakeStoreProductDTO product){
        return productService.updateProduct(productId, product);
    }

    @DeleteMapping("products/{productId}")
    public FakeStoreProductDTO deleteProduct(@PathVariable Long productId){
        return productService.deleteProduct(productId);
    }
}
