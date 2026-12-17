package com.keyin.warehouse_api.service;

import com.keyin.warehouse_api.bst.OrderBST;
import com.keyin.warehouse_api.exceptions.InvalidRequestException;
import com.keyin.warehouse_api.exceptions.ResourceNotFoundException;
import com.keyin.warehouse_api.model.Customer;
import com.keyin.warehouse_api.model.Order;
import com.keyin.warehouse_api.model.OrderItem;
import com.keyin.warehouse_api.model.Product;
import com.keyin.warehouse_api.repository.CustomerRepository;
import com.keyin.warehouse_api.repository.OrderItemRepository;
import com.keyin.warehouse_api.repository.OrderRepository;
import com.keyin.warehouse_api.repository.ProductRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final OrderItemRepository orderItemRepository;
    private final OrderBST orderBST = new OrderBST();

    public OrderService(OrderRepository orderRepository, CustomerRepository customerRepository,
                        ProductRepository productRepository, OrderItemRepository orderItemRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.productRepository = productRepository;
        this.orderItemRepository = orderItemRepository;
    }

    @PostConstruct
    public void initializePriorityTree() {
        for (Order order : orderRepository.findAll()) {
            orderBST.insert(order);
        }
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order createOrder(Long customerId, Order order) {
        if (order == null || customerId == null) {
            throw new InvalidRequestException("Order and customer ID are required.");
        }
        if (order.getId() != null) {
            throw new InvalidRequestException("A new order must not have an ID.");
        }
        if (order.getOrderDate() == null) {
            throw new InvalidRequestException("Order date is required.");
        }
        if (order.getPriorityLevel() < 1 || order.getPriorityLevel() > 10) {
            throw new InvalidRequestException("Priority must be between 1 and 10.");
        }

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with ID: " + customerId));

        List<OrderItem> items = order.getOrderItems();
        if (items == null || items.isEmpty()) {
            throw new InvalidRequestException("An order must contain at least one item.");
        }
        Map<Long, Long> quantities = new HashMap<>();
        for (OrderItem item : items) {
            if (item == null || item.getId() != null || item.getQuantity() <= 0
                    || item.getProduct() == null || item.getProduct().getId() == null) {
                throw new InvalidRequestException("Each new order item requires a product ID and positive quantity.");
            }
            Long productId = item.getProduct().getId();
            Product product = productRepository.findById(productId)
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + productId));
            long totalQuantity = quantities.getOrDefault(productId, 0L) + item.getQuantity();
            if (totalQuantity > product.getStock()) {
                throw new InvalidRequestException("Insufficient stock for product: " + productId);
            }
            quantities.put(productId, totalQuantity);
            item.setProduct(product);
        }

        order.setCustomer(customer);
        Order savedOrder = orderRepository.save(order);
        List<OrderItem> savedItems = new ArrayList<>();
        for (OrderItem item : items) {
            item.setOrder(savedOrder);
            savedItems.add(orderItemRepository.save(item));
        }
        savedOrder.setOrderItems(savedItems);

        synchronized (orderBST) {
            orderBST.insert(savedOrder);
        }
        return savedOrder;
    }

    public List<Integer> getPriorityInorder() {
        synchronized (orderBST) {
            return orderBST.inorder();
        }
    }

    public Order getHighestPriority() {
        Long orderId;
        synchronized (orderBST) {
            Order highest = orderBST.findHighest();
            if (highest == null) {
                throw new ResourceNotFoundException("No orders exist in the priority tree.");
            }
            orderId = highest.getId();
        }
        return findPriorityOrder(orderId);
    }

    public Order getLowestPriority() {
        Long orderId;
        synchronized (orderBST) {
            Order lowest = orderBST.findLowest();
            if (lowest == null) {
                throw new ResourceNotFoundException("No orders exist in the priority tree.");
            }
            orderId = lowest.getId();
        }
        return findPriorityOrder(orderId);
    }

    private Order findPriorityOrder(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with ID: " + orderId));
    }
}
