package com.example.demo.service;

import com.example.demo.dto.cart.*;
import com.example.demo.entity.Customer;
import com.example.demo.entity.Product;
import com.example.demo.entity.ShoppingCart;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.ShoppingCartRepository;
import com.example.demo.service.impl.CartServiceImpl;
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
class CartServiceImplTest {
    @Mock ShoppingCartRepository carts;
    @Mock CustomerRepository customers;
    @Mock ProductRepository products;
    @InjectMocks CartServiceImpl service;

    private CartRequestDto request() {
        CartItemRequestDto item = new CartItemRequestDto(); item.setProductId(10L); item.setQuantity(2);
        CartRequestDto dto = new CartRequestDto(); dto.setCustomerId(1L); dto.setItems(List.of(item)); return dto;
    }

    @Test
    void create_success() {
        Customer c = new Customer(); c.setId(1L);
        Product p = new Product(); p.setId(10L); p.setName("Mouse"); p.setPrice(new BigDecimal("500"));
        when(customers.findById(1L)).thenReturn(Optional.of(c));
        when(products.findById(10L)).thenReturn(Optional.of(p));
        when(carts.save(any(ShoppingCart.class))).thenAnswer(inv -> inv.getArgument(0));
        CartResponseDto result = service.create(request());
        assertEquals(1L, result.getCustomerId()); assertEquals(1, result.getItems().size());
    }

    @Test
    void create_productNotFound_throwsException() {
        Customer c = new Customer(); c.setId(1L);
        when(customers.findById(1L)).thenReturn(Optional.of(c));
        when(products.findById(10L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> service.create(request()));
    }

    @Test
    void getById_notFound_throwsException() {
        when(carts.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> service.getById(99L));
    }
}
