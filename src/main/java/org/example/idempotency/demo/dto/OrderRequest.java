package org.example.idempotency.demo.dto;

import java.math.BigDecimal;

public record OrderRequest(
        String customerId,
        String productId,
        int quantity,
        BigDecimal amount
) {
}

