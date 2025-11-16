package com.sanaz.assignments.service;

import com.sanaz.assignments.mapper.ProductEntityMapper;
import com.sanaz.assignments.mapper.ProductModelMapper;
import com.sanaz.assignments.model.Product;
import com.sanaz.assignments.persistence.postgres.ProductPersistence;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductEntityMapper productEntityMapper;
    private final ProductModelMapper productModelMapper;
    private final com.sanaz.assignments.persistence.h2.ProductPersistence productPersistenceH2;
    private final ProductPersistence productPersistencePostgres;

    public Product save(Product product, long sellerId) {
        if (sellerId == 1) {
            com.sanaz.assignments.entity.h2.Product productH2 = productPersistenceH2.save(productEntityMapper.mapToH2(product));
            return productModelMapper.mapFromH2(productH2);
        } else if (sellerId == 2) {
            com.sanaz.assignments.entity.postgres.Product productPostgres = productPersistencePostgres.save(productEntityMapper.mapToPostgres(product));
            return productModelMapper.mapFromPostgres(productPostgres);
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    public Product find(long id, long sellerId) {
        if (sellerId == 1) {
            return productPersistenceH2.findById(id)
                    .map(productModelMapper::mapFromH2)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        } else if (sellerId == 2) {
            return productPersistencePostgres.findById(id)
                    .map(productModelMapper::mapFromPostgres)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }
}
