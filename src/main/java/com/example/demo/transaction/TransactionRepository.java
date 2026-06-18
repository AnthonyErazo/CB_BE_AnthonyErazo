package com.example.demo.transaction;

import org.springframework.data.jpa.repository.JpaRepository;

/** Spring Data JPA repository for transactions. */
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}
