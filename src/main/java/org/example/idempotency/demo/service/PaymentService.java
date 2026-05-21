package org.example.idempotency.demo.service;

import org.example.idempotency.demo.event.OrderCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {
    private static final Logger log = LoggerFactory.getLogger(PaymentService.class);

    public void processPayment(OrderCreatedEvent event) {
        log.info("[payment] Processing payment for orderId={}, customerId={}, amount={}",
                event.orderId(), event.customerId(), event.amount());

        try {
            Thread.sleep(250);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        log.info("[payment] Payment processed for orderId={}", event.orderId());
    }
}

