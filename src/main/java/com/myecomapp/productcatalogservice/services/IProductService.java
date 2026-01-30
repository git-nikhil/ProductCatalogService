package com.myecomapp.productcatalogservice.services;

import com.myecomapp.productcatalogservice.dtos.FakeStoreProductDTO;

import java.util.List;

public interface IProductService {
    public List<FakeStoreProductDTO> getAllProducts();
    public FakeStoreProductDTO getProductById(Long productId);
    public FakeStoreProductDTO createProduct(FakeStoreProductDTO product);
    public FakeStoreProductDTO updateProduct(Long productId, FakeStoreProductDTO product);
    public FakeStoreProductDTO deleteProduct(Long productId);
}
