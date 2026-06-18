package com.example.demo.config;

import com.example.demo.account.Account;
import com.example.demo.account.AccountRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;

/** Seeds two demo accounts (ids 1 and 2) at startup. */
@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedAccounts(AccountRepository repository) {
        return args -> repository.saveAll(List.of(
                new Account("0001-2345-6789", new BigDecimal("1000.00")),
                new Account("0002-9876-5432", new BigDecimal("250.50"))
        ));
    }
}
