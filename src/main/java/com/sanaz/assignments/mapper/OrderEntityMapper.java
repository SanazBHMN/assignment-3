package com.sanaz.assignments.mapper;


import com.sanaz.assignments.entity.h2.*;
import org.springframework.stereotype.Component;

@Component
public class OrderEntityMapper {
    public com.sanaz.assignments.entity.h2.Order mapToH2(com.sanaz.assignments.model.Order modelOrder) {
        return Order.builder()
                .id(modelOrder.getId())
                .date(modelOrder.getDate())
                .seller(Seller.builder()
                        .country(modelOrder.getSeller().getCountry())
                        .contactEmail(modelOrder.getSeller().getContactEmail())
                        .build())
                .shipment(Shipment.builder()
                        .id(modelOrder.getShipment().getId())
                        .carrierName(modelOrder.getShipment().getCarrierName())
                        .deliveryDate(modelOrder.getShipment().getDeliveryDate())
                        .trackingNumber(modelOrder.getShipment().getTrackingNumber())
                        .startDate(modelOrder.getShipment().getStartDate())
                        .build())
                .products(modelOrder.getProducts().stream()
                        .map(product -> Product.builder()
                                .id(product.getId())
                                .name(product.getName())
                                .quantity(product.getQuantity())
                                .build())
                        .toList())
                .status(OrderStatus.valueOf(modelOrder.getStatus().name()))
                .build();
    }

    public com.sanaz.assignments.entity.postgres.Order mapToPostgres(com.sanaz.assignments.model.Order modelOrder) {
        return com.sanaz.assignments.entity.postgres.Order.builder()
                .id(modelOrder.getId())
                .date(modelOrder.getDate())
                .seller(com.sanaz.assignments.entity.postgres.Seller.builder()
                        .country(modelOrder.getSeller().getCountry())
                        .contactEmail(modelOrder.getSeller().getContactEmail())
                        .build())
                .shipment(com.sanaz.assignments.entity.postgres.Shipment.builder()
                        .id(modelOrder.getShipment().getId())
                        .carrierName(modelOrder.getShipment().getCarrierName())
                        .deliveryDate(modelOrder.getShipment().getDeliveryDate())
                        .trackingNumber(modelOrder.getShipment().getTrackingNumber())
                        .startDate(modelOrder.getShipment().getStartDate())
                        .build())
                .products(modelOrder.getProducts().stream()
                        .map(product -> com.sanaz.assignments.entity.postgres.Product.builder()
                                .id(product.getId())
                                .name(product.getName())
                                .quantity(product.getQuantity())
                                .build())
                        .toList())
                .status(com.sanaz.assignments.entity.postgres.OrderStatus.valueOf(modelOrder.getStatus().name()))
                .build();
    }
}
