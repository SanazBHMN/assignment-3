package com.sanaz.assignments.model;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@Builder
@ToString
public class Product {
    private Long id;
    private String name;
    private long quantity;
}

