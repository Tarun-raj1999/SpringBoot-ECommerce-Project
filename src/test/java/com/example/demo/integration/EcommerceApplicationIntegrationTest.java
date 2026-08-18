package com.example.demo.integration;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@ActiveProfiles("test")
class EcommerceApplicationIntegrationTest {

    @Test
    void applicationContextLoads() {
        // // This test verifies that the complete Spring application context can start using the test profile.
        assertTrue(true);
    }
}
