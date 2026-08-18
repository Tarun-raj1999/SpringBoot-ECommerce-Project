package com.example.demo.service;

import com.example.demo.dto.cart.*;
import java.util.List;

public interface CartService {
    CartResponseDto create(CartRequestDto dto);
    List<CartResponseDto> getAll();
    CartResponseDto getById(Long id);
    CartResponseDto update(Long id, CartRequestDto dto);
    void delete(Long id);
}
