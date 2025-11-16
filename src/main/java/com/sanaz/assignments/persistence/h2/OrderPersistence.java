package com.sanaz.assignments.persistence.h2;

import com.sanaz.assignments.entity.h2.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderPersistence extends JpaRepository<Order, Long> {
}
