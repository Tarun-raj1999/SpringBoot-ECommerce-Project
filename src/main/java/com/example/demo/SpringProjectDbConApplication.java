package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableAsync       // // Enables methods annotated with @Async to run on other threads.
@EnableScheduling  // // Enables scheduled jobs such as periodic inventory reports.
public class SpringProjectDbConApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpringProjectDbConApplication.class, args);
    }
}
