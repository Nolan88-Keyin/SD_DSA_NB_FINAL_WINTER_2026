package com.keyin.warehouse_api.controller;

import com.keyin.warehouse_api.dto.CreateOrderRequest;
import com.keyin.warehouse_api.dto.OrderResponse;
import com.keyin.warehouse_api.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    @Transactional(readOnly = true)
    public List<OrderResponse> getAllOrders() {
        return orderService.getAllOrders().stream().map(OrderResponse::from).toList();
    }

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(
            @RequestParam("customerId") Long customerId, @RequestBody CreateOrderRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(OrderResponse.from(orderService.createOrder(customerId, request.toOrder())));
    }

    @GetMapping({"/priority", "/priority/inorder"})
    public List<Integer> getPriorities() {
        return orderService.getPriorityInorder();
    }

    @GetMapping("/priority/highest")
    @Transactional(readOnly = true)
    public OrderResponse getHighestPriority() {
        return OrderResponse.from(orderService.getHighestPriority());
    }

    @GetMapping("/priority/lowest")
    @Transactional(readOnly = true)
    public OrderResponse getLowestPriority() {
        return OrderResponse.from(orderService.getLowestPriority());
    }
}
