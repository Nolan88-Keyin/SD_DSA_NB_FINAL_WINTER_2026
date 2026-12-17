package com.keyin.warehouse_api.dto;

import com.keyin.warehouse_api.model.Order;
import com.keyin.warehouse_api.model.OrderItem;
import com.keyin.warehouse_api.model.Product;

import java.time.LocalDate;
import java.util.List;

public record CreateOrderRequest(Long id, LocalDate orderDate, int priorityLevel, List<Item> orderItems) {
    public Order toOrder() {
        Order order = new Order();
        order.setId(id);
        order.setOrderDate(orderDate);
        order.setPriorityLevel(priorityLevel);
        if (orderItems != null) {
            order.setOrderItems(orderItems.stream().map(item -> item == null ? null : item.toOrderItem()).toList());
        } else {
            order.setOrderItems(null);
        }
        return order;
    }

    public record Item(Long id, int quantity, ProductReference product) {
        public OrderItem toOrderItem() {
            OrderItem item = new OrderItem();
            item.setId(id);
            item.setQuantity(quantity);
            if (product != null) {
                Product entity = new Product();
                entity.setId(product.id());
                item.setProduct(entity);
            }
            return item;
        }
    }

    public record ProductReference(Long id) {
    }
}
