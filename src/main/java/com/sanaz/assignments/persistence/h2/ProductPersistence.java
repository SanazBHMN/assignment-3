package com.sanaz.assignments.persistence.h2;

import com.sanaz.assignments.entity.h2.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductPersistence extends JpaRepository<Product, Long> {
}
