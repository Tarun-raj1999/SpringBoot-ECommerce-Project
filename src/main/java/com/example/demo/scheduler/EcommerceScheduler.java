package com.example.demo.scheduler;

import com.example.demo.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class EcommerceScheduler {
    private static final Logger log = LoggerFactory.getLogger(EcommerceScheduler.class);
    private final ProductRepository products;

    public EcommerceScheduler(ProductRepository products) { this.products = products; }

    @Scheduled(cron = "${scheduler.inventory.cron}")
    public void inventoryReport() {
        // // Runs according to scheduler.inventory.cron. Keeping cron in properties makes it easy to change per profile.
        long count = products.count();
        log.info("Hourly inventory check: {} products currently stored", count);
    }
}
