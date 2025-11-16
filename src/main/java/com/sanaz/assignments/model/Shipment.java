package com.sanaz.assignments.model;


import lombok.*;

import java.sql.Date;

@Getter
@Setter
@AllArgsConstructor
@Builder
@ToString
public class Shipment {
    private Long id;
    private String carrierName;
    private String trackingNumber;
    private Date startDate;
    private Date deliveryDate;
}
