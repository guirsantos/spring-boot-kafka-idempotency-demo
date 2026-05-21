package org.example.idempotency.demo.service;

import java.time.Instant;
import java.util.UUID;

import org.example.idempotency.demo.dto.OrderRequest;
import org.example.idempotency.demo.dto.OrderResponse;
import org.example.idempotency.demo.event.OrderCreatedEvent;
import org.example.idempotency.demo.producer.OrderProducer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    private static final Logger log = LoggerFactory.getLogger(OrderService.class);

    private final PaymentService paymentService;
    private final OrderProducer orderProducer;

    public OrderService(PaymentService paymentService, OrderProducer orderProducer) {
        this.paymentService = paymentService;
        this.orderProducer = orderProducer;
    }

    public OrderResponse createOrderSync(OrderRequest request) {
        String orderId = UUID.randomUUID().toString();
        log.info("[order][sync] Received request for orderId={}, customerId={}, productId={}, qty={}, amount={}",
                orderId, request.customerId(), request.productId(), request.quantity(), request.amount());

        OrderCreatedEvent event = new OrderCreatedEvent(orderId, request.customerId(), request.amount(), Instant.now());
        log.info("[order][sync] Creating orderId={} and processing payment in-request", orderId);
        paymentService.processPayment(event);

        return new OrderResponse(orderId, "COMPLETED", "Order created and payment processed (sync)", Instant.now());
    }

    public OrderResponse createOrderAsync(OrderRequest request) {
        String orderId = UUID.randomUUID().toString();
        log.info("[order][async] Received request for orderId={}, customerId={}, productId={}, qty={}, amount={}",
                orderId, request.customerId(), request.productId(), request.quantity(), request.amount());

        OrderCreatedEvent event = new OrderCreatedEvent(orderId, request.customerId(), request.amount(), Instant.now());
        log.info("[order][async] Creating orderId={} and publishing event to Kafka", orderId);
        orderProducer.publishOrderCreated(event);

        return new OrderResponse(orderId, "ACCEPTED", "Order accepted; payment will be processed asynchronously", Instant.now());
    }
}

