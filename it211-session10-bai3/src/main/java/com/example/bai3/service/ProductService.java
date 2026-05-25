package com.example.bai3.service;

import com.example.bai3.model.entity.Product;
import com.example.bai3.repository.ProductRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@AllArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    public Product findBySku(String sku) {
        return productRepository.findBySku(sku).orElseThrow(() -> {
            log.error("Product not found");
            return new RuntimeException("Product not found");
        });
    }

    public Product inventoryImport(String sku, Long quantity) {
        Product product = findBySku(sku);
        if (quantity <= 0) {
            log.error("Quantity must be greater than 0");
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }
        product.setQuantity(product.getQuantity() + quantity);
        return product;
    }

    public Product inventoryExport(String sku, Long quantity) {
        return productRepository.inventoryExport(sku, quantity).orElseThrow(() -> {
            log.error("Đã xảy ra lỗi");
            return new RuntimeException("Đã xảy ra lỗi");
        });
    }

    public List<Product> inventoryLowStock() {
        return productRepository.inventoryLowStock();
    }
}
