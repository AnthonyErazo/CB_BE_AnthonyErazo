package com.example.demo.account;

/** Thrown when an account does not exist. Mapped to HTTP 404. */
public class AccountNotFoundException extends RuntimeException {

    public AccountNotFoundException(Long id) {
        super("Account not found");
    }
}
