package com.example.demo.service;

import com.example.demo.dto.order.OrderItemRequestDto;
import com.example.demo.dto.order.OrderRequestDto;
import com.example.demo.dto.order.OrderResponseDto;
import com.example.demo.entity.Customer;
import com.example.demo.entity.Order;
import com.example.demo.entity.Product;
import com.example.demo.entity.enums.OrderStatus;
import com.example.demo.exception.InsufficientStockException;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.impl.OrderServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceImplTest {
    @Mock OrderRepository orders;
    @Mock CustomerRepository customers;
    @Mock ProductRepository products;
    @InjectMocks OrderServiceImpl service;

    private Customer customer;
    private Product product;
    private OrderRequestDto request;

    @BeforeEach
    void setUp() {
        customer = new Customer(); customer.setId(1L); customer.setName("Tarun");
        product = new Product(); product.setId(10L); product.setName("Laptop");
        product.setPrice(new BigDecimal("1000")); product.setStockQuantity(5);
        OrderItemRequestDto item = new OrderItemRequestDto(); item.setProductId(10L); item.setQuantity(2);
        request = new OrderRequestDto(); request.setCustomerId(1L); request.setItems(List.of(item));
    }

    @Test
    void create_success_calculatesTotalAndReducesStock() {
        when(customers.findById(1L)).thenReturn(Optional.of(customer));
        when(products.findById(10L)).thenReturn(Optional.of(product));
        when(orders.save(any(Order.class))).thenAnswer(inv -> inv.getArgument(0));
        OrderResponseDto result = service.create(request);
        assertEquals(new BigDecimal("2000"), result.getTotalAmount());
        assertEquals(3, product.getStockQuantity());
        verify(orders).save(any(Order.class));
    }

    @Test
    void create_customerNotFound_throwsException() {
        when(customers.findById(1L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> service.create(request));
        verifyNoInteractions(products);
    }

    @Test
    void create_insufficientStock_throwsException() {
        product.setStockQuantity(1);
        when(customers.findById(1L)).thenReturn(Optional.of(customer));
        when(products.findById(10L)).thenReturn(Optional.of(product));
        assertThrows(InsufficientStockException.class, () -> service.create(request));
        verify(orders, never()).save(any());
    }

    @Test
    void getById_notFound_throwsException() {
        when(orders.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> service.getById(99L));
    }

    @Test
    void updateStatus_success() {
        Order order = new Order(); order.setId(1L); order.setCustomer(customer);
        order.setStatus(OrderStatus.CREATED); order.setTotalAmount(BigDecimal.ZERO);
        when(orders.findById(1L)).thenReturn(Optional.of(order));
        OrderResponseDto result = service.updateStatus(1L, OrderStatus.CONFIRMED);
        assertEquals(OrderStatus.CONFIRMED, result.getStatus());
    }
}
