-- Run this once in MySQL before starting Spring Boot.
CREATE DATABASE IF NOT EXISTS ecommerce_db;
USE ecommerce_db;

-- Do not manually create application tables.
-- Hibernate creates/updates them because:
-- spring.jpa.hibernate.ddl-auto=update
