package com.myecomapp.productcatalogservice.services;

import com.myecomapp.productcatalogservice.clients.FakeStoreAPIClient;
import com.myecomapp.productcatalogservice.dtos.FakeStoreProductDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService implements IProductService{

    private final FakeStoreAPIClient fakeStoreAPIClient;

    public ProductService(FakeStoreAPIClient fakeStoreAPIClient) {
        this.fakeStoreAPIClient = fakeStoreAPIClient;
    }

    @Override
    public List<FakeStoreProductDTO> getAllProducts(){
        return fakeStoreAPIClient.getAllProducts();
    }

    @Override
    public FakeStoreProductDTO getProductById(Long productId){
        return fakeStoreAPIClient.getProductById(productId);
    }

    @Override
    public FakeStoreProductDTO createProduct(FakeStoreProductDTO product){
        return fakeStoreAPIClient.createProduct(product);
    }

    @Override
    public FakeStoreProductDTO updateProduct(Long productId, FakeStoreProductDTO product){
        return fakeStoreAPIClient.updateProduct(productId, product);
    }

    @Override
    public FakeStoreProductDTO deleteProduct(Long productId){
        return fakeStoreAPIClient.deleteProduct(productId);
    }
}
