package com.btvn.bai5.service;

import com.btvn.bai5.dto.CheckoutRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class CheckoutService {

    private final OrderService orderService;
    private final PaymentService paymentService;
    private final InventoryService inventoryService;

    public void checkout(CheckoutRequest request) {

        log.info("Checkout started");

        orderService.createOrder(
                request.getOrderCode(),
                request.getAmount()
        );

        paymentService.processPayment(
                request.getAmount()
        );

        inventoryService.deductInventory();

        log.info("Checkout completed");
    }
}
