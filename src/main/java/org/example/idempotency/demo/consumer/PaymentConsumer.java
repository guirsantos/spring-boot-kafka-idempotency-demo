package org.example.idempotency.demo.consumer;

import org.example.idempotency.demo.event.OrderCreatedEvent;
import org.example.idempotency.demo.service.PaymentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class PaymentConsumer {
    private static final Logger log = LoggerFactory.getLogger(PaymentConsumer.class);

    private final PaymentService paymentService;

    public PaymentConsumer(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @KafkaListener(topics = "${app.kafka.topics.order-created}")
    public void onOrderCreated(OrderCreatedEvent event) {
        log.info("[kafka][consumer] Received OrderCreatedEvent orderId={} customerId={} amount={}",
                event.orderId(), event.customerId(), event.amount());
        paymentService.processPayment(event);
    }
}

