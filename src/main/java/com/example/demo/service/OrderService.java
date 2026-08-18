package com.example.demo.service;

import com.example.demo.dto.order.*;
import java.math.BigDecimal;
import java.util.List;

public interface OrderService {
    OrderResponseDto create(OrderRequestDto dto);
    List<OrderResponseDto> getAll();
    OrderResponseDto getById(Long id);
    OrderResponseDto updateStatus(Long id, com.example.demo.entity.enums.OrderStatus status);
    void delete(Long id);
    List<OrderResponseDto> findOrdersWithTotalAmountGreaterThan(BigDecimal amount);
}
