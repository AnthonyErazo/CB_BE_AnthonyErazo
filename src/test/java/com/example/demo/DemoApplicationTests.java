package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Smoke test: boots the whole application context (Web + JPA + H2 + config)
 * to prove every bean wires together correctly.
 */
@SpringBootTest
class DemoApplicationTests {

    @Test
    void contextLoads() {
    }
}
