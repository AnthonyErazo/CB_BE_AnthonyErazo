package com.example.demo.account;

import java.math.BigDecimal;

/** Thrown when a withdrawal would overdraw an account. Mapped to HTTP 422. */
public class InsufficientFundsException extends RuntimeException {

    public InsufficientFundsException(Long accountId, BigDecimal balance, BigDecimal amount) {
        super("Insufficient funds in account");
    }
}
