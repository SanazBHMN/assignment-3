package com.sanaz.assignments.persistence.postgres;

import com.sanaz.assignments.entity.postgres.Seller;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SellerPersistence extends JpaRepository<Seller, Long> {
}
