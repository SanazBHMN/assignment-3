package com.sanaz.assignments.persistence.postgres;

import com.sanaz.assignments.entity.postgres.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderPersistence extends JpaRepository<Order, Long> {
}
