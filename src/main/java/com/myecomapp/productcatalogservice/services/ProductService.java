package com.myecomapp.productcatalogservice.services;

import com.myecomapp.productcatalogservice.clients.FakeStoreAPIClient;
import com.myecomapp.productcatalogservice.dtos.FakeStoreProductDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final FakeStoreAPIClient fakeStoreAPIClient;

    public ProductService(FakeStoreAPIClient fakeStoreAPIClient) {
        this.fakeStoreAPIClient = fakeStoreAPIClient;
    }

    public List<FakeStoreProductDTO> getAllProducts(){
        return fakeStoreAPIClient.getAllProducts();
    }

    public FakeStoreProductDTO getProductById(Long productId){
        return fakeStoreAPIClient.getProductById(productId);
    }

    public FakeStoreProductDTO createProduct(FakeStoreProductDTO product){
        return fakeStoreAPIClient.createProduct(product);
    }
    
    public FakeStoreProductDTO updateProduct(Long productId, FakeStoreProductDTO product){
        return fakeStoreAPIClient.updateProduct(productId, product);
    }
}
