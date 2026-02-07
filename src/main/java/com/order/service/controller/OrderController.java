package com.order.service.controller;

import com.order.service.dto.OrderRequest;
import com.order.service.dto.OrderResponse;
import com.order.service.service.OrderService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public Mono<OrderResponse> create(@RequestBody OrderRequest request) {
        return service.createOrder(request);
    }
}
