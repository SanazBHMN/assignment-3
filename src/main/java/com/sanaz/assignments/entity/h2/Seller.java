package com.sanaz.assignments.entity.h2;

import jakarta.persistence.*;
import lombok.*;

@Entity(name = "seller-h2")
@Table(name = "sellers")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class Seller {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String country;

    private String contactEmail;
}
