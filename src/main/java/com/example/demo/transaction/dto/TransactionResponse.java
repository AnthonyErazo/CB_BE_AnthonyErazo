package com.example.demo.transaction.dto;

import com.example.demo.transaction.TransactionType;

import java.math.BigDecimal;
import java.time.Instant;

/** API view of a registered movement. */
public record TransactionResponse(
        Long id,
        TransactionType type,
        BigDecimal amount,
        Instant createdAt,
        Long accountId
) {
}
