package com.example.demo.account;

import com.example.demo.account.dto.AccountResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** Reads accounts and maps them to the API DTO. */
@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository repository;

    public AccountResponse getById(Long id) {
        Account account = repository.findById(id)
                .orElseThrow(() -> new AccountNotFoundException(id));
        return new AccountResponse(account.getId(), account.getAccountNumber(), account.getBalance());
    }
}
