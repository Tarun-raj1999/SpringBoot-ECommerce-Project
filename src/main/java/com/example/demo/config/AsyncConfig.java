package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import java.util.concurrent.Executor;

@Configuration
public class AsyncConfig {

    @Bean(name = "ecommerceTaskExecutor")
    public Executor ecommerceTaskExecutor() {
        // // ThreadPoolTaskExecutor reuses worker threads instead of creating a new
        // // thread for every request. This is useful for background work.
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(4);
        executor.setMaxPoolSize(8);
        executor.setQueueCapacity(100);
        executor.setThreadNamePrefix("ecommerce-");
        executor.initialize();
        return executor;
    }
}
