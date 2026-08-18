package com.example.demo.service;

import com.example.demo.dto.customer.CustomerRequestDto;
import com.example.demo.dto.customer.CustomerResponseDto;
import com.example.demo.entity.Customer;
import com.example.demo.entity.enums.CustomerStatus;
import com.example.demo.exception.DuplicateResourceException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.service.impl.CustomerServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CustomerServiceImplTest {
    @Mock CustomerRepository repo;
    @InjectMocks CustomerServiceImpl service;

    private CustomerRequestDto request;
    private Customer customer;

    @BeforeEach
    void setUp() {
        request = new CustomerRequestDto();
        request.setName("Tarun"); request.setEmail("tarun@test.com");
        request.setPassword("Password@123"); request.setPhone("9876543210");
        request.setAddress("Chennai"); request.setStatus(CustomerStatus.ACTIVE);
        customer = new Customer(); customer.setId(1L); customer.setName("Tarun");
        customer.setEmail("tarun@test.com"); customer.setPassword("Password@123");
        customer.setPhone("9876543210"); customer.setAddress("Chennai");
        customer.setStatus(CustomerStatus.ACTIVE);
    }

    @Test
    void create_success() {
        when(repo.findByEmail(request.getEmail())).thenReturn(Optional.empty());
        when(repo.save(any(Customer.class))).thenReturn(customer);
        CustomerResponseDto result = service.create(request);
        assertEquals(1L, result.getId());
        assertEquals("Tarun", result.getName());
        verify(repo).save(any(Customer.class));
    }

    @Test
    void create_duplicateEmail_throwsException() {
        when(repo.findByEmail(request.getEmail())).thenReturn(Optional.of(customer));
        assertThrows(DuplicateResourceException.class, () -> service.create(request));
        verify(repo, never()).save(any());
    }

    @Test
    void getById_notFound_throwsException() {
        when(repo.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> service.getById(99L));
    }

    @Test
    void getAll_success() {
        when(repo.findAll()).thenReturn(List.of(customer));
        assertEquals(1, service.getAll().size());
    }

    @Test
    void update_success() {
        when(repo.findById(1L)).thenReturn(Optional.of(customer));
        when(repo.save(any(Customer.class))).thenReturn(customer);
        request.setName("Updated");
        CustomerResponseDto result = service.update(1L, request);
        assertEquals("Updated", result.getName());
        verify(repo).save(customer);
    }

    @Test
    void delete_notFound_throwsException() {
        when(repo.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> service.delete(99L));
    }
}
