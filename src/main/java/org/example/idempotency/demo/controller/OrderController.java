package org.example.idempotency.demo.controller;

import org.example.idempotency.demo.dto.OrderRequest;
import org.example.idempotency.demo.dto.OrderResponse;
import org.example.idempotency.demo.service.OrderService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/orders", produces = MediaType.APPLICATION_JSON_VALUE)
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping(value = "/sync", consumes = MediaType.APPLICATION_JSON_VALUE)
    public OrderResponse createSync(@RequestBody OrderRequest request) {
        return orderService.createOrderSync(request);
    }

    @PostMapping(value = "/async", consumes = MediaType.APPLICATION_JSON_VALUE)
    public OrderResponse createAsync(@RequestBody OrderRequest request) {
        return orderService.createOrderAsync(request);
    }
}

