package com.example.demo.transaction.dto;

import com.example.demo.transaction.TransactionType;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

/** Incoming movement payload; validation lives here. */
public record TransactionRequest(

        @NotNull(message = "accountId is required")
        @Positive(message = "accountId must be a positive number")
        Long accountId,

        @NotNull(message = "type is required (DEPOSIT or WITHDRAWAL)")
        TransactionType type,

        @NotNull(message = "amount is required")
        @Positive(message = "amount must be greater than zero")
        @Digits(integer = 13, fraction = 2, message = "amount must have at most 2 decimals")
        BigDecimal amount
) {
}
