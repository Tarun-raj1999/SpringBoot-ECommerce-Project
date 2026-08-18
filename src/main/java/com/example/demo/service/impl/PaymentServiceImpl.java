package com.example.demo.service.impl;

import com.example.demo.dto.payment.*;
import com.example.demo.entity.*;
import com.example.demo.entity.enums.PaymentStatus;
import com.example.demo.exception.*;
import com.example.demo.repository.*;
import com.example.demo.service.PaymentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class PaymentServiceImpl implements PaymentService {
    private final PaymentRepository payments;
    private final OrderRepository orders;

    public PaymentServiceImpl(PaymentRepository payments, OrderRepository orders) {
        this.payments = payments; this.orders = orders;
    }

    @Override @Transactional
    public PaymentResponseDto create(PaymentRequestDto dto) {
        Order order = orders.findById(dto.getOrderId())
                .orElseThrow(() -> new ResourceNotFoundException("Order not found: " + dto.getOrderId()));
        if (payments.findByOrderId(order.getId()).isPresent())
            throw new DuplicateResourceException("Payment already exists for this order");
        Payment p = new Payment();
        p.setOrder(order); p.setAmount(dto.getAmount());
        p.setStatus(dto.getStatus() == null ? PaymentStatus.PENDING : dto.getStatus());
        p.setPaymentMethod(dto.getPaymentMethod());
        return toDto(payments.save(p));
    }

    @Override @Transactional(readOnly = true)
    public List<PaymentResponseDto> getAll() { return payments.findAll().stream().map(this::toDto).toList(); }

    @Override @Transactional(readOnly = true)
    public PaymentResponseDto getById(Long id) {
        return toDto(payments.findById(id).orElseThrow(() -> new ResourceNotFoundException("Payment not found: " + id)));
    }

    @Override @Transactional
    public PaymentResponseDto update(Long id, PaymentRequestDto dto) {
        Payment p = payments.findById(id).orElseThrow(() -> new ResourceNotFoundException("Payment not found: " + id));
        p.setAmount(dto.getAmount()); p.setStatus(dto.getStatus()); p.setPaymentMethod(dto.getPaymentMethod());
        return toDto(p);
    }

    @Override @Transactional
    public void delete(Long id) {
        Payment p = payments.findById(id).orElseThrow(() -> new ResourceNotFoundException("Payment not found: " + id));
        payments.delete(p);
    }

    private PaymentResponseDto toDto(Payment p) {
        PaymentResponseDto d = new PaymentResponseDto();
        d.setId(p.getId()); d.setOrderId(p.getOrder().getId()); d.setAmount(p.getAmount());
        d.setStatus(p.getStatus()); d.setPaymentMethod(p.getPaymentMethod()); d.setCreatedAt(p.getCreatedAt());
        return d;
    }
}
