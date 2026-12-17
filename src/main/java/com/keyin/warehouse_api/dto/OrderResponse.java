package com.keyin.warehouse_api.dto;

import com.keyin.warehouse_api.model.Customer;
import com.keyin.warehouse_api.model.Order;
import com.keyin.warehouse_api.model.OrderItem;

import java.time.LocalDate;
import java.util.List;

public record OrderResponse(Long id, LocalDate orderDate, int priorityLevel,
                            CustomerResponse customer, List<ItemResponse> orderItems) {
    public static OrderResponse from(Order order) {
        return new OrderResponse(order.getId(), order.getOrderDate(), order.getPriorityLevel(),
                CustomerResponse.from(order.getCustomer()),
                order.getOrderItems().stream().map(ItemResponse::from).toList());
    }

    public record CustomerResponse(Long id, String name, String email) {
        public static CustomerResponse from(Customer customer) {
            return new CustomerResponse(customer.getId(), customer.getName(), customer.getEmail());
        }
    }

    public record ItemResponse(Long id, int quantity, ProductResponse product) {
        public static ItemResponse from(OrderItem item) {
            return new ItemResponse(item.getId(), item.getQuantity(), ProductResponse.from(item.getProduct()));
        }
    }
}
