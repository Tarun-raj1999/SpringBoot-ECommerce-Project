package com.example.demo.service;

import com.example.demo.dto.payment.*;
import com.example.demo.entity.Order;
import com.example.demo.entity.Payment;
import com.example.demo.entity.enums.PaymentStatus;
import com.example.demo.exception.DuplicateResourceException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.PaymentRepository;
import com.example.demo.service.impl.PaymentServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PaymentServiceImplTest {
    @Mock PaymentRepository payments;
    @Mock OrderRepository orders;
    @InjectMocks PaymentServiceImpl service;

    private PaymentRequestDto request() {
        PaymentRequestDto dto = new PaymentRequestDto(); dto.setOrderId(1L);
        dto.setAmount(new BigDecimal("2000")); dto.setStatus(PaymentStatus.SUCCESS); dto.setPaymentMethod("CARD"); return dto;
    }

    @Test
    void create_success() {
        Order order = new Order(); order.setId(1L);
        Payment payment = new Payment(); payment.setId(2L); payment.setOrder(order);
        payment.setAmount(new BigDecimal("2000")); payment.setStatus(PaymentStatus.SUCCESS); payment.setPaymentMethod("CARD");
        when(orders.findById(1L)).thenReturn(Optional.of(order));
        when(payments.findByOrderId(1L)).thenReturn(Optional.empty());
        when(payments.save(any(Payment.class))).thenReturn(payment);
        PaymentResponseDto result = service.create(request());
        assertEquals(2L, result.getId()); assertEquals(PaymentStatus.SUCCESS, result.getStatus());
    }

    @Test
    void create_duplicate_throwsException() {
        Order order = new Order(); order.setId(1L);
        Payment existing = new Payment(); existing.setOrder(order);
        when(orders.findById(1L)).thenReturn(Optional.of(order));
        when(payments.findByOrderId(1L)).thenReturn(Optional.of(existing));
        assertThrows(DuplicateResourceException.class, () -> service.create(request()));
    }

    @Test
    void getById_notFound_throwsException() {
        when(payments.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> service.getById(99L));
    }
}