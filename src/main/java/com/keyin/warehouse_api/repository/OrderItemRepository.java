package com.keyin.warehouse_api.repository;

import com.keyin.warehouse_api.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
