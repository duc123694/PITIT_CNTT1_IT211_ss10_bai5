package com.btvn.bai5.service;

import com.btvn.bai5.entity.Order;
import com.btvn.bai5.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final OrderRepository orderRepository;

    public Order createOrder(String orderCode, Double amount) {

        Order order = Order.builder()
                .orderCode(orderCode)
                .totalAmount(amount)
                .status("PENDING")
                .build();

        log.info("Creating order {}", orderCode);

        return orderRepository.save(order);
    }
}
