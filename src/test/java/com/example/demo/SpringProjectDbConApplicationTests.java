package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
class SpringProjectDbConApplicationTests {
    @Test
    void contextLoads() {
        // // Verifies that Spring Boot can create all required beans with the test database profile.
    }
}
