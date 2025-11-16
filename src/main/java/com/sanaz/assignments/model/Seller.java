package com.sanaz.assignments.model;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@Builder
@ToString
public class Seller {
    private long id;
    private String country;
    private String contactEmail;
}
