package com.example.demo.controller;

import com.example.demo.dto.cart.CartResponseDto;
import com.example.demo.service.CartService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(CartController.class)
class CartControllerTest {
    @Autowired MockMvc mockMvc;
    @MockBean CartService service;

    @Test
    void create_validRequest_returns201() throws Exception {
        when(service.create(any())).thenReturn(response());
        mockMvc.perform(post("/api/carts").contentType(MediaType.APPLICATION_JSON).content("""
            {"customerId":1,"items":[{"productId":10,"quantity":2}]}
            """)).andExpect(status().isCreated());
    }

    @Test
    void create_invalidRequest_returns400() throws Exception {
        mockMvc.perform(post("/api/carts").contentType(MediaType.APPLICATION_JSON).content("""
            {"customerId":null,"items":[]}
            """)).andExpect(status().isBadRequest());
    }

    @Test
    void getAll_returns200() throws Exception {
        when(service.getAll()).thenReturn(List.of(response()));
        mockMvc.perform(get("/api/carts")).andExpect(status().isOk());
    }

    @Test
    void delete_returns204() throws Exception {
        mockMvc.perform(delete("/api/carts/1")).andExpect(status().isNoContent());
    }

    private CartResponseDto response() { CartResponseDto d = new CartResponseDto(); d.setId(1L); d.setCustomerId(1L); d.setActive(true); return d; }
}
