package org.example.idempotency.demo.dto;

import java.time.Instant;

public record OrderResponse(
        String orderId,
        String status,
        String message,
        Instant timestamp
) {
}

