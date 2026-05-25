package com.example.bai3.service;

import com.example.bai3.model.entity.WarehouseKeeper;
import com.example.bai3.repository.ProductRepository;
import com.example.bai3.repository.WarehouseKeeperRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@Slf4j
public class WarehouseKeeperService {
    private final WarehouseKeeperRepository warehouseKeeperRepository;

    public WarehouseKeeper createWarehouseKeeper(WarehouseKeeper warehouseKeeper) {
        return warehouseKeeperRepository.save(warehouseKeeper);
    }

    public WarehouseKeeper findById(Long id) {
        return warehouseKeeperRepository.findById(id).orElseThrow(() -> {
            log.error("WarehouseKeeper not found");
            return new RuntimeException("WarehouseKeeper not found");
        });
    }

}
