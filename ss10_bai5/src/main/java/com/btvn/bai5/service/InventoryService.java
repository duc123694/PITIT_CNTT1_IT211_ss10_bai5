package com.btvn.bai5.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class InventoryService {

    public void deductInventory() {

        log.info("Updating inventory");

        throw new RuntimeException(
                "Inventory Update Failed"
        );
    }
}
