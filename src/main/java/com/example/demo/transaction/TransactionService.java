package com.example.demo.transaction;

import com.example.demo.account.Account;
import com.example.demo.account.AccountNotFoundException;
import com.example.demo.account.AccountRepository;
import com.example.demo.transaction.dto.TransactionRequest;
import com.example.demo.transaction.dto.TransactionResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;

/** Registers a movement: loads the account, applies the rule, saves balance + movement atomically. */
@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class TransactionService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    public TransactionResponse register(TransactionRequest request) {
        Account account = accountRepository.findById(request.accountId())
                .orElseThrow(() -> new AccountNotFoundException(request.accountId()));

        BigDecimal amount = request.amount().setScale(2, RoundingMode.HALF_UP);
        switch (request.type()) {
            case DEPOSIT -> account.deposit(amount);
            case WITHDRAWAL -> account.withdraw(amount);
        }

        Transaction movement = transactionRepository.save(
                new Transaction(request.type(), amount, account.getId(), Instant.now()));

        // Audit trail without sensitive data (no amount / no balance).
        log.info("Registered {} movement on account {}", request.type(), account.getId());

        return new TransactionResponse(
                movement.getId(),
                movement.getType(),
                movement.getAmount(),
                movement.getCreatedAt(),
                movement.getAccountId());
    }
}
