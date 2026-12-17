package com.keyin.warehouse_api.service;

import com.keyin.warehouse_api.algorithm.InsertionSort;
import com.keyin.warehouse_api.exceptions.InvalidRequestException;
import com.keyin.warehouse_api.model.Product;
import com.keyin.warehouse_api.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    private final InsertionSort insertionSort = new InsertionSort();

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product createProduct(Product product) {
        if (product == null) {
            throw new InvalidRequestException("Product is required.");
        }
        if (product.getId() != null) {
            throw new InvalidRequestException("A new product must not have an ID.");
        }
        if (product.getName() == null || product.getName().isBlank()) {
            throw new InvalidRequestException("Product name is required.");
        }
        if (!Double.isFinite(product.getPrice()) || product.getPrice() < 0) {
            throw new InvalidRequestException("Price must be a non-negative number.");
        }
        if (product.getStock() < 0) {
            throw new InvalidRequestException("Stock cannot be negative.");
        }
        if (product.getOrderItems() != null && !product.getOrderItems().isEmpty()) {
            throw new InvalidRequestException("A new product must not contain order items.");
        }
        return productRepository.save(product);
    }

    // TODO: Fix sorting logic
    public List<Product> sortByPrice(List<Product> products) {
        return insertionSort.sortByPrice(new ArrayList<>(products));
    }

    public List<Product> sortByStock(List<Product> products) {
        return insertionSort.sortByStock(new ArrayList<>(products));
    }

    public List<Product> getSortedProducts(String by) {
        if ("price".equals(by)) {
            return sortByPrice(getAllProducts());
        }
        if ("stock".equals(by)) {
            return sortByStock(getAllProducts());
        }
        throw new InvalidRequestException("Sort by must be 'price' or 'stock'.");
    }
}