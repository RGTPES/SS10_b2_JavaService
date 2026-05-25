package org.example.ss10_b2_javaservice.repository;

import org.example.ss10_b2_javaservice.model.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
