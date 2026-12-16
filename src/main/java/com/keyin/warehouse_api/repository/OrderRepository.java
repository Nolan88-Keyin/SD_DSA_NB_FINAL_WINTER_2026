package com.keyin.warehouse_api.repository;

import com.keyin.warehouse_api.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
