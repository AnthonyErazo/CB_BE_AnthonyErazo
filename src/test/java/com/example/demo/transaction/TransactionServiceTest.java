package com.example.demo.transaction;

import com.example.demo.account.Account;
import com.example.demo.account.AccountNotFoundException;
import com.example.demo.account.AccountRepository;
import com.example.demo.account.InsufficientFundsException;
import com.example.demo.transaction.dto.TransactionRequest;
import com.example.demo.transaction.dto.TransactionResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/** Verifies the balance rules with both repositories mocked (no Spring, no DB). */
@ExtendWith(MockitoExtension.class)
class TransactionServiceTest {

    @Mock
    private AccountRepository accountRepository;

    @Mock
    private TransactionRepository transactionRepository;

    private TransactionService service;

    @BeforeEach
    void setUp() {
        service = new TransactionService(accountRepository, transactionRepository);
    }

    @Test
    void register_deposit_increasesBalanceAndStoresMovement() {
        Account account = account(1L, "100.00");
        when(accountRepository.findById(1L)).thenReturn(Optional.of(account));
        when(transactionRepository.save(any(Transaction.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        TransactionResponse response = service.register(
                new TransactionRequest(1L, TransactionType.DEPOSIT, new BigDecimal("50.00")));

        assertThat(account.getBalance()).isEqualByComparingTo("150.00");
        assertThat(response.type()).isEqualTo(TransactionType.DEPOSIT);
        assertThat(response.amount()).isEqualByComparingTo("50.00");
        assertThat(response.accountId()).isEqualTo(1L);
        assertThat(response.createdAt()).isNotNull();
    }

    @Test
    void register_withdrawal_decreasesBalance() {
        Account account = account(1L, "100.00");
        when(accountRepository.findById(1L)).thenReturn(Optional.of(account));
        when(transactionRepository.save(any(Transaction.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        service.register(new TransactionRequest(1L, TransactionType.WITHDRAWAL, new BigDecimal("30.00")));

        assertThat(account.getBalance()).isEqualByComparingTo("70.00");
    }

    @Test
    void register_withdrawal_beyondBalance_isRejectedAndStoresNothing() {
        Account account = account(1L, "100.00");
        when(accountRepository.findById(1L)).thenReturn(Optional.of(account));

        assertThatThrownBy(() -> service.register(
                new TransactionRequest(1L, TransactionType.WITHDRAWAL, new BigDecimal("150.00"))))
                .isInstanceOf(InsufficientFundsException.class);

        assertThat(account.getBalance()).isEqualByComparingTo("100.00");
        verify(transactionRepository, never()).save(any());
    }

    @Test
    void register_throwsWhenAccountMissing() {
        when(accountRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.register(
                new TransactionRequest(99L, TransactionType.DEPOSIT, new BigDecimal("10.00"))))
                .isInstanceOf(AccountNotFoundException.class);

        verify(transactionRepository, never()).save(any());
    }

    private static Account account(Long id, String balance) {
        Account account = new Account("0001-2345-6789", new BigDecimal(balance));
        ReflectionTestUtils.setField(account, "id", id);
        return account;
    }
}
