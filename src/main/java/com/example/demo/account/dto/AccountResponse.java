package com.example.demo.account.dto;

import java.math.BigDecimal;

/** API view of an account. */
public record AccountResponse(
        Long id,
        String accountNumber,
        BigDecimal balance
) {
}
