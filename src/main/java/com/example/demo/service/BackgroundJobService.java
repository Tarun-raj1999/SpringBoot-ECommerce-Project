package com.example.demo.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class BackgroundJobService {
    private static final Logger log = LoggerFactory.getLogger(BackgroundJobService.class);

    @Async("ecommerceTaskExecutor")
    public void runAsyncJob() {
        // // @Async executes this method on a worker thread instead of the HTTP request thread.
        log.info("Async job started on thread: {}", Thread.currentThread().getName());
        try { Thread.sleep(1000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        log.info("Async job completed on thread: {}", Thread.currentThread().getName());
    }
}
