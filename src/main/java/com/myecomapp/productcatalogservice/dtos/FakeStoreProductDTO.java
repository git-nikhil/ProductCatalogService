package com.myecomapp.productcatalogservice.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FakeStoreProductDTO {
//    [
//    {
//        "id": 0,
//            "title": "string",
//            "price": 0.1,
//            "description": "string",
//            "category": "string",
//            "image": "http://example.com"
//    }
//]
    private int id;
    private String title;
    private double price;
    private String description;
    private String category;
    private String image;
}
