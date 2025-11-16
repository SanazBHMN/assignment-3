package com.sanaz.assignments.persistence.postgres;

import com.sanaz.assignments.entity.postgres.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductPersistence extends JpaRepository<Product, Long> {
}
