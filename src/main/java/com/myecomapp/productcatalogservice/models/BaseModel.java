package com.myecomapp.productcatalogservice.models;

import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class BaseModel {

    @Id
    private Long Id;
    private Date CreatedAt;
    private Date UpdatedAt;

}
