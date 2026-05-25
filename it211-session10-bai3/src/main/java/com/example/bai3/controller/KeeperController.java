package com.example.bai3.controller;

import com.example.bai3.model.dto.response.ApiDataResponse;
import com.example.bai3.model.entity.WarehouseKeeper;
import com.example.bai3.service.WarehouseKeeperService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/keepers")
public class KeeperController {
    private final WarehouseKeeperService warehouseKeeperService;

    public KeeperController(WarehouseKeeperService warehouseKeeperService) {
        this.warehouseKeeperService = warehouseKeeperService;
    }

    @GetMapping
    public ResponseEntity<ApiDataResponse<WarehouseKeeper>> createKeeper(WarehouseKeeper data) {
        WarehouseKeeper keeper = warehouseKeeperService.createWarehouseKeeper(data);
        log.info("Thêm thành công keeper: {}", keeper);
        return new ResponseEntity<>(new ApiDataResponse<>(true, "Thêm keeper thành công", keeper, null, HttpStatus.CREATED), HttpStatus.CREATED);
    }
}
