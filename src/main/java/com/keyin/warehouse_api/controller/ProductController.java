package com.keyin.warehouse_api.controller;

import com.keyin.warehouse_api.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.keyin.warehouse_api.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping("/sorted")
    public List<Product> getSorted(@RequestParam String by) {
        // TODO: handle multiple sort types
        return productService.sortByPrice(productService.getAllProducts());
    }
}
