package com.sanaz.assignments.mapper;

import com.sanaz.assignments.entity.h2.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductEntityMapper {

    public Product mapToH2(com.sanaz.assignments.model.Product product) {
        return Product.builder()
                .id(product.getId())
                .name(product.getName())
                .quantity(product.getQuantity())
                .build();
    }

    public com.sanaz.assignments.entity.postgres.Product mapToPostgres(com.sanaz.assignments.model.Product product) {
        return com.sanaz.assignments.entity.postgres.Product.builder()
                .id(product.getId())
                .name(product.getName())
                .quantity(product.getQuantity())
                .build();
    }
}
