package com.order.service.dto;


public record OrderRequest(
        Long customerId,
        Double amount,
        String description
) {}
