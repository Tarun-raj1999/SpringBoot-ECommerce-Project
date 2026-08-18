package com.example.demo.service;

import com.example.demo.dto.payment.*;
import java.util.List;

public interface PaymentService {
    PaymentResponseDto create(PaymentRequestDto dto);
    List<PaymentResponseDto> getAll();
    PaymentResponseDto getById(Long id);
    PaymentResponseDto update(Long id, PaymentRequestDto dto);
    void delete(Long id);
}
