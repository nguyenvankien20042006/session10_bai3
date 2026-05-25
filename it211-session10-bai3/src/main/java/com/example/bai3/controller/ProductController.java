package com.example.bai3.controller;

import com.example.bai3.model.dto.response.ApiDataResponse;
import com.example.bai3.model.entity.Product;
import com.example.bai3.service.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private static final Logger log = LoggerFactory.getLogger(ProductController.class);
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<ApiDataResponse<Product>> createProduct(@RequestBody Product data) {
        Product product = productService.createProduct(data);
        log.info("Thêm thành công product: {}", product);
        return new ResponseEntity<>(new ApiDataResponse<>(
                true,
                "Thêm product thành công",
                product,
                null,
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }
}
