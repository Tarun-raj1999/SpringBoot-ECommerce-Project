package com.example.demo.controller;

import com.example.demo.dto.product.ProductResponseDto;
import com.example.demo.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductController.class)
class ProductControllerTest {
    @Autowired MockMvc mockMvc;
    @MockBean ProductService service;

    @Test
    void create_validRequest_returns201() throws Exception {
        when(service.create(any())).thenReturn(response());
        mockMvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON).content("""
            {"name":"Laptop","description":"Test","price":50000,"stockQuantity":10}
            """)).andExpect(status().isCreated());
    }

    @Test
    void create_invalidRequest_returns400() throws Exception {
        mockMvc.perform(post("/api/products").contentType(MediaType.APPLICATION_JSON).content("""
            {"name":"","price":0,"stockQuantity":-1}
            """)).andExpect(status().isBadRequest());
    }

    @Test
    void getAll_returns200() throws Exception {
        when(service.getAll()).thenReturn(List.of(response()));
        mockMvc.perform(get("/api/products")).andExpect(status().isOk());
    }

    @Test
    void uploadImage_returns200() throws Exception {
        when(service.uploadImage(any(Long.class), any())).thenReturn(response());
        MockMultipartFile file = new MockMultipartFile("file", "photo.jpg", "image/jpeg", "abc".getBytes());
        mockMvc.perform(multipart("/api/products/1/image").file(file)).andExpect(status().isOk());
    }

    private ProductResponseDto response() { ProductResponseDto d = new ProductResponseDto(); d.setId(1L); d.setName("Laptop"); return d; }
}
