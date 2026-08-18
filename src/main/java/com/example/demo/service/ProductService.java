package com.example.demo.service;

import com.example.demo.dto.product.*;
import org.springframework.web.multipart.MultipartFile;
import java.math.BigDecimal;
import java.util.List;

public interface ProductService {
    ProductResponseDto create(ProductRequestDto dto);
    List<ProductResponseDto> getAll();
    ProductResponseDto getById(Long id);
    ProductResponseDto update(Long id, ProductRequestDto dto);
    void delete(Long id);
    ProductResponseDto uploadImage(Long id, MultipartFile file);
    byte[] downloadImage(Long id);
    List<ProductResponseDto> findByPriceRange(BigDecimal min, BigDecimal max);
}
