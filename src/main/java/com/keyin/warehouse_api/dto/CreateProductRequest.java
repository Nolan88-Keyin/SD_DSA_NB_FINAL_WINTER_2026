package com.keyin.warehouse_api.dto;

import com.keyin.warehouse_api.model.Product;

public record CreateProductRequest(String name, double price, int stock) {
    public Product toProduct() {
        Product product = new Product();
        product.setName(name);
        product.setPrice(price);
        product.setStock(stock);
        return product;
    }
}
