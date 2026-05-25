package com.example.bai3.controller;

import com.example.bai3.model.dto.response.ApiDataResponse;
import com.example.bai3.model.entity.Product;
import com.example.bai3.service.ProductService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/inventory")
@AllArgsConstructor
public class InventoryController {
    private final ProductService productService;

    @PostMapping("/import")
    public ResponseEntity<ApiDataResponse<Product>> importProduct(@RequestBody String sku, @RequestBody Long quantity, @RequestBody Long keeperId) {
        Product product = productService.inventoryImport(sku, quantity);
        log.info("Nhân viên {} nhập hàng thành công {}", keeperId, product);
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Thêm product thành công", product, null, HttpStatus.OK), HttpStatus.OK);
    }

    @PostMapping("/export")
    public ResponseEntity<ApiDataResponse<Product>> exportProduct(@RequestBody String sku, @RequestBody Long quantity, @RequestBody Long keeperId) {
        Product product = productService.inventoryExport(sku, quantity);
        log.info("Nhân viên {} xuất hàng thành công {}", keeperId, product);
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Xuất product thành công", product, null, HttpStatus.OK), HttpStatus.OK);
    }

    @GetMapping("/low-stock")
    public ResponseEntity<ApiDataResponse<List<Product>>> getLowStock() {
        log.info("Lấy danh sách sản phẩm có quantity < 5 thành công");
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Xuất product thành công", productService.inventoryLowStock(), null, HttpStatus.OK), HttpStatus.OK);
    }
}
