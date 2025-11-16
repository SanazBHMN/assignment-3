package com.sanaz.assignments.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class Order {
    private Long id;
    private Date date;
    private Seller seller;
    private List<Product> products;
    private Shipment shipment;
    private OrderStatus status;
}
