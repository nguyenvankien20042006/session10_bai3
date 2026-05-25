package com.example.bai3.aspect;

import com.example.bai3.model.entity.Product;
import com.example.bai3.repository.ProductRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@Aspect
@AllArgsConstructor
public class ProductAspect {
    private ProductRepository productRepository;

    @Before("execution(* com.example.bai3.service.ProductService.inventoryExport(..))")
    public void beforeInventoryExport(JoinPoint joinPoint) {
        String sku = (String) joinPoint.getArgs()[0];
        Long quantity = (Long) joinPoint.getArgs()[1];
        Product product = productRepository.findBySku(sku).orElseThrow(() -> new RuntimeException("Product not found"));
        if (product.getQuantity() < quantity) {
            log.warn("Số lượng xuất hàng vượt quá tồn kho hiện tại!");
            throw new IllegalArgumentException("Số lượng xuất hàng vượt quá tồn kho hiện tại!");
        }
    }
}
