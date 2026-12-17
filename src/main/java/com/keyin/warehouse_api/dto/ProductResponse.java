package com.keyin.warehouse_api.dto;

import com.keyin.warehouse_api.model.Product;

public record ProductResponse(Long id, String name, double price, int stock) {
    public static ProductResponse from(Product product) {
        return new ProductResponse(product.getId(), product.getName(), product.getPrice(), product.getStock());
    }
}
