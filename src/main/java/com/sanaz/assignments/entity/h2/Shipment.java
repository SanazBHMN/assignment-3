package com.sanaz.assignments.entity.h2;


import jakarta.persistence.*;
import lombok.*;

import java.sql.Date;

@Entity(name = "shipment-h2")
@Table(name = "shipments")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class Shipment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String carrierName;

    private String trackingNumber;

    private Date startDate;

    private Date deliveryDate;
}
