package com.myecomapp.productcatalogservice.clients;

import com.myecomapp.productcatalogservice.dtos.FakeStoreProductDTO;
import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RequestCallback;
import org.springframework.web.client.ResponseExtractor;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component
public class FakeStoreAPIClient {

    private final RestTemplate restTemplate;

    public FakeStoreAPIClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public <T> ResponseEntity<T> putForEntity(String url, @Nullable Object request, Class<T> responseType, Object... uriVariables) throws RestClientException {
        RequestCallback requestCallback = restTemplate.httpEntityCallback(request, responseType);
        ResponseExtractor<ResponseEntity<T>> responseExtractor = restTemplate.responseEntityExtractor(responseType);
        return restTemplate.execute(url, HttpMethod.PUT, requestCallback, responseExtractor, uriVariables);
    }

    public List<FakeStoreProductDTO> getAllProducts(){
        FakeStoreProductDTO[] products = restTemplate.getForObject("https://fakestoreapi.com/products", FakeStoreProductDTO[].class);
        assert products != null;
        return List.of(products);
    }

    public FakeStoreProductDTO getProductById(Long productId){
        return restTemplate.getForObject("https://fakestoreapi.com/products/" + productId, FakeStoreProductDTO.class);
    }

    public FakeStoreProductDTO createProduct(FakeStoreProductDTO product){
        return restTemplate.postForObject("https://fakestoreapi.com/products", product, FakeStoreProductDTO.class);
    }

    public FakeStoreProductDTO updateProduct(Long productId, FakeStoreProductDTO product){
        ResponseEntity<FakeStoreProductDTO> responseEntity = putForEntity("https://fakestoreapi.com/products/" + productId, product, FakeStoreProductDTO.class);
        assert responseEntity.getBody() != null;
        return responseEntity.getBody();
    }
    public FakeStoreProductDTO deleteProduct(Long productId){
        restTemplate.delete("https://fakestoreapi.com/products/{productId}",productId);
        return getProductById(productId);
    }
}
