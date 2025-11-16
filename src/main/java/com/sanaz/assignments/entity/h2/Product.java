package com.sanaz.assignments.entity.h2;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity(name = "product-h2")
@Table(name = "products")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToMany(mappedBy = "products")
    private List<Order> orders;

    private String name;

    private long quantity;
}

