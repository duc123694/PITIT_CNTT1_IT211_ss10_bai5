package com.btvn.bai5.dto;
import lombok.Data;

@Data
public class CheckoutRequest {

    private String orderCode;

    private Double amount;
}