package com.order.service.domain;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("ORDERS")
public record Order(
        @Id Long id,
        Long customerId,
        Double amount,
        String description,
        String status
) {}