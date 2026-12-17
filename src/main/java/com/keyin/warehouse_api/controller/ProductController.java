package com.keyin.warehouse_api.controller;

import com.keyin.warehouse_api.dto.CreateProductRequest;
import com.keyin.warehouse_api.dto.ProductResponse;
import com.keyin.warehouse_api.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<ProductResponse> getAllProducts() {
        return productService.getAllProducts().stream().map(ProductResponse::from).toList();
    }

    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(@RequestBody CreateProductRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ProductResponse.from(productService.createProduct(request.toProduct())));
    }

    @GetMapping("/sorted")
    public List<ProductResponse> getSortedProducts(@RequestParam("by") String by) {
        return productService.getSortedProducts(by).stream().map(ProductResponse::from).toList();
    }
}
