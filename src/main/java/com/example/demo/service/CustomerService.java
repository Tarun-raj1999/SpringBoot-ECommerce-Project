package com.example.demo.service;

import com.example.demo.dto.customer.*;
import com.example.demo.entity.enums.CustomerStatus;
import java.util.List;

public interface CustomerService {
    CustomerResponseDto create(CustomerRequestDto dto);
    List<CustomerResponseDto> getAll();
    CustomerResponseDto getById(Long id);
    CustomerResponseDto update(Long id, CustomerRequestDto dto);
    void delete(Long id);
    List<CustomerResponseDto> searchByName(String name);
    List<CustomerResponseDto> findByStatus(CustomerStatus status);
}
