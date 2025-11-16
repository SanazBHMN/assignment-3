package com.sanaz.assignments.service;

import com.sanaz.assignments.mapper.OrderEntityMapper;
import com.sanaz.assignments.mapper.OrderModelMapper;
import com.sanaz.assignments.model.Order;
import com.sanaz.assignments.persistence.h2.OrderPersistence;
import com.sanaz.assignments.persistence.h2.SellerPersistence;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class OrderService {

    private final com.sanaz.assignments.persistence.postgres.OrderPersistence orderPersistencePostgres;

    private final OrderPersistence orderPersistenceH2;

    private final com.sanaz.assignments.persistence.postgres.SellerPersistence sellerPersistencePostgres;

    private final SellerPersistence sellerPersistenceH2;

    private final OrderEntityMapper orderEntityMapper;

    private final OrderModelMapper orderModelMapper;

    public OrderService(@Qualifier("com.sanaz.assignments.persistence.postgres.OrderPersistence")
                        com.sanaz.assignments.persistence.postgres.OrderPersistence orderPersistencePostgres,

                        @Qualifier("com.sanaz.assignments.persistence.h2.OrderPersistence")
                        OrderPersistence orderPersistenceH2,

                        @Qualifier("com.sanaz.assignments.persistence.postgres.SellerPersistence")
                        com.sanaz.assignments.persistence.postgres.SellerPersistence sellerPersistencePostgres,

                        @Qualifier("com.sanaz.assignments.persistence.h2.SellerPersistence")
                        SellerPersistence sellerPersistenceH2,

                        OrderEntityMapper orderEntityMapper,

                        OrderModelMapper orderModelMapper
    ) {

        this.orderPersistencePostgres = orderPersistencePostgres;
        this.orderPersistenceH2 = orderPersistenceH2;
        this.sellerPersistencePostgres = sellerPersistencePostgres;
        this.sellerPersistenceH2 = sellerPersistenceH2;
        this.orderEntityMapper = orderEntityMapper;
        this.orderModelMapper = orderModelMapper;
    }

    public com.sanaz.assignments.model.Order save(com.sanaz.assignments.model.Order order, long sellerId) {
        if (sellerId == 1) {
            com.sanaz.assignments.entity.h2.Order orderH2 = orderPersistenceH2.save(orderEntityMapper.mapToH2(order));
            return orderModelMapper.mapFromH2(orderH2);
        } else if (sellerId == 2) {
            com.sanaz.assignments.entity.postgres.Order orderPostgres = orderPersistencePostgres.save(orderEntityMapper.mapToPostgres(order));
            return orderModelMapper.mapFromPostgres(orderPostgres);
        } else {
            return null;
        }
    }

    public Order find(long id, long sellerId) {
        if (sellerId == 1) {
            return orderPersistenceH2.findById(id)
                    .map(orderModelMapper::mapFromH2)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        } else if (sellerId == 2) {
            return orderPersistencePostgres.findById(id)
                    .map(orderModelMapper::mapFromPostgres)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        } else {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

}
