package com.example.demo.controller;

import com.example.demo.dto.payment.PaymentResponseDto;
import com.example.demo.entity.enums.PaymentStatus;
import com.example.demo.service.PaymentService;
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

@WebMvcTest(PaymentController.class)
class PaymentControllerTest {
    @Autowired MockMvc mockMvc;
    @MockBean PaymentService service;

    @Test
    void create_validRequest_returns201() throws Exception {
        when(service.create(any())).thenReturn(response());
        mockMvc.perform(post("/api/payments").contentType(MediaType.APPLICATION_JSON).content("""
            {"orderId":1,"amount":2000,"status":"SUCCESS","paymentMethod":"CARD"}
            """)).andExpect(status().isCreated());
    }

    @Test
    void create_invalidRequest_returns400() throws Exception {
        mockMvc.perform(post("/api/payments").contentType(MediaType.APPLICATION_JSON).content("""
            {"orderId":null,"amount":0}
            """)).andExpect(status().isBadRequest());
    }

    @Test
    void getAll_returns200() throws Exception {
        when(service.getAll()).thenReturn(List.of(response()));
        mockMvc.perform(get("/api/payments")).andExpect(status().isOk());
    }

    @Test
    void delete_returns204() throws Exception {
        mockMvc.perform(delete("/api/payments/1")).andExpect(status().isNoContent());
    }

    private PaymentResponseDto response() { PaymentResponseDto d = new PaymentResponseDto(); d.setId(1L); d.setOrderId(1L); d.setAmount(java.math.BigDecimal.valueOf(2000)); d.setStatus(PaymentStatus.SUCCESS); return d; }
}