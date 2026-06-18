package com.example.demo.account;

import org.springframework.data.jpa.repository.JpaRepository;

/** Spring Data JPA repository for accounts. */
public interface AccountRepository extends JpaRepository<Account, Long> {
}
