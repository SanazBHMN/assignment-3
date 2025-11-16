package com.sanaz.assignments.mapper;

import com.sanaz.assignments.model.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductModelMapper {

    public Product mapFromH2(com.sanaz.assignments.entity.h2.Product productH2) {
        return Product.builder()
                .id(productH2.getId())
                .name(productH2.getName())
                .quantity(productH2.getQuantity())
                .build();
    }

    public Product mapFromPostgres(com.sanaz.assignments.entity.postgres.Product productPostgres) {
        return Product.builder()
                .id(productPostgres.getId())
                .name(productPostgres.getName())
                .quantity(productPostgres.getQuantity())
                .build();
    }
}
