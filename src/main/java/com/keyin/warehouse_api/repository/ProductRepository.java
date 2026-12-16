package com.keyin.warehouse_api.repository;

import com.keyin.warehouse_api.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
