package com.sanaz.assignments.mapper;

import com.sanaz.assignments.entity.h2.Order;
import org.springframework.stereotype.Component;

@Component
public class OrderModelMapper {
    public com.sanaz.assignments.model.Order mapFromH2(Order orderH2) {
        return com.sanaz.assignments.model.Order.builder()
                .id(orderH2.getId())
                .date(orderH2.getDate())
                .seller(com.sanaz.assignments.model.Seller.builder()
                        .country(orderH2.getSeller().getCountry())
                        .contactEmail(orderH2.getSeller().getContactEmail())
                        .build())
                .shipment(com.sanaz.assignments.model.Shipment.builder()
                        .id(orderH2.getShipment().getId())
                        .carrierName(orderH2.getShipment().getCarrierName())
                        .deliveryDate(orderH2.getShipment().getDeliveryDate())
                        .trackingNumber(orderH2.getShipment().getTrackingNumber())
                        .startDate(orderH2.getShipment().getStartDate())
                        .build())
                .products(orderH2.getProducts().stream()
                        .map(product -> com.sanaz.assignments.model.Product.builder()
                                .id(product.getId())
                                .name(product.getName())
                                .quantity(product.getQuantity())
                                .build())
                        .toList())
                .status(com.sanaz.assignments.model.OrderStatus.valueOf(orderH2.getStatus().name()))
                .build();
    }


    public com.sanaz.assignments.model.Order mapFromPostgres(com.sanaz.assignments.entity.postgres.Order orderPostgres) {
        return com.sanaz.assignments.model.Order.builder()
                .id(orderPostgres.getId())
                .date(orderPostgres.getDate())
                .seller(com.sanaz.assignments.model.Seller.builder()
                        .country(orderPostgres.getSeller().getCountry())
                        .contactEmail(orderPostgres.getSeller().getContactEmail())
                        .build())
                .shipment(com.sanaz.assignments.model.Shipment.builder()
                        .id(orderPostgres.getShipment().getId())
                        .carrierName(orderPostgres.getShipment().getCarrierName())
                        .deliveryDate(orderPostgres.getShipment().getDeliveryDate())
                        .trackingNumber(orderPostgres.getShipment().getTrackingNumber())
                        .startDate(orderPostgres.getShipment().getStartDate())
                        .build())
                .products(orderPostgres.getProducts().stream()
                        .map(product -> com.sanaz.assignments.model.Product.builder()
                                .id(product.getId())
                                .name(product.getName())
                                .quantity(product.getQuantity())
                                .build())
                        .toList())
                .status(com.sanaz.assignments.model.OrderStatus.valueOf(orderPostgres.getStatus().name()))
                .build();
    }
}
