package com.myecomapp.productcatalogservice.services;

import com.myecomapp.productcatalogservice.dtos.FakeStoreProductDTO;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class ProductService {

    private final RestTemplate restTemplate = new RestTemplate();

    public List<FakeStoreProductDTO> getAllProducts(){
        FakeStoreProductDTO[] products = restTemplate.getForObject("https://fakestoreapi.com/products", FakeStoreProductDTO[].class);
        return List.of(products);
    }
    
}
