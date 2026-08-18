package com.example.demo.service;

import com.example.demo.dto.product.ProductRequestDto;
import com.example.demo.dto.product.ProductResponseDto;
import com.example.demo.entity.Product;
import com.example.demo.entity.enums.ProductStatus;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.impl.ProductServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {
    @Mock ProductRepository repo;
    ProductServiceImpl service;
    private ProductRequestDto request;
    private Product product;

    @BeforeEach
    void setUp() {
        // // ProductServiceImpl's constructor also needs a storage path (normally injected via @Value).
        // // @InjectMocks can't supply a plain String, so we construct the service manually here.
        service = new ProductServiceImpl(repo, "test-uploads");

        request = new ProductRequestDto(); request.setName("Laptop");
        request.setDescription("Test laptop"); request.setPrice(new BigDecimal("50000"));
        request.setStockQuantity(10); request.setStatus(ProductStatus.ACTIVE);
        product = new Product(); product.setId(1L); product.setName("Laptop");
        product.setDescription("Test laptop"); product.setPrice(new BigDecimal("50000"));
        product.setStockQuantity(10); product.setStatus(ProductStatus.ACTIVE);
    }

    @Test
    void create_success() {
        when(repo.save(any(Product.class))).thenReturn(product);
        ProductResponseDto result = service.create(request);
        assertEquals(1L, result.getId());
        assertEquals("Laptop", result.getName());
    }

    @Test
    void getById_success() {
        when(repo.findById(1L)).thenReturn(Optional.of(product));
        assertEquals("Laptop", service.getById(1L).getName());
    }

    @Test
    void getById_notFound_throwsException() {
        when(repo.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> service.getById(99L));
    }

    @Test
    void getAll_success() {
        when(repo.findAll()).thenReturn(List.of(product));
        assertEquals(1, service.getAll().size());
    }

    @Test
    void delete_success() {
        when(repo.findById(1L)).thenReturn(Optional.of(product));
        service.delete(1L);
        verify(repo).delete(product);
    }

    @Test
    void findByPriceRange_success() {
        when(repo.findProductsByPriceRange(any(), any())).thenReturn(List.of(product));
        assertEquals(1, service.findByPriceRange(new BigDecimal("1"), new BigDecimal("100000")).size());
    }
}