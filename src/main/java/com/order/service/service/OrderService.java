package com.order.service.service;

import com.order.service.domain.Order;
import com.order.service.dto.OrderRequest;
import com.order.service.dto.OrderResponse;
import com.order.service.repository.OrderRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class OrderService {

    private final OrderRepository repo;

    public OrderService(OrderRepository repo) {
        this.repo = repo;
    }

    public Mono<OrderResponse> createOrder(OrderRequest request) {

        Order order = new Order(
                null,
                request.customerId(),
                request.amount(),
                request.description(),
                "CREATED"
        );

        return repo.save(order)
                .map(saved -> new OrderResponse(
                        saved.id(),
                        saved.customerId(),
                        saved.amount(),
                        saved.description(),
                        saved.status()
                ));
    }
}
