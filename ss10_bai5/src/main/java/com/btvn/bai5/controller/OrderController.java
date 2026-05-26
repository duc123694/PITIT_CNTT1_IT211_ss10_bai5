package com.btvn.bai5.controller;

import com.btvn.bai5.dto.CheckoutRequest;
import com.btvn.bai5.service.CheckoutService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final CheckoutService checkoutService;

    @PostMapping("/checkout")
    public String checkout(
            @RequestBody CheckoutRequest request
    ) {

        checkoutService.checkout(request);

        return "Checkout Success";
    }
}