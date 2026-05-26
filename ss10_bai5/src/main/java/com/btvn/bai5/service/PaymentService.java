package com.btvn.bai5.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PaymentService {

    public void processPayment(Double amount) {

        log.info("Processing payment: {}", amount);

    }
}