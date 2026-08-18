package com.example.demo.controller;

import com.example.demo.dto.customer.CustomerResponseDto;
import com.example.demo.service.CustomerService;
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

@WebMvcTest(CustomerController.class)
class CustomerControllerTest {
    @Autowired MockMvc mockMvc;
    @MockBean CustomerService service;

    @Test
    void create_validRequest_returns201() throws Exception {
        when(service.create(any())).thenReturn(response());
        mockMvc.perform(post("/api/customers").contentType(MediaType.APPLICATION_JSON).content("""
            {"name":"Tarun","email":"tarun@test.com","password":"Password@123","phone":"9876543210","address":"Chennai"}
            """)).andExpect(status().isCreated());
    }

    @Test
    void create_invalidRequest_returns400() throws Exception {
        mockMvc.perform(post("/api/customers").contentType(MediaType.APPLICATION_JSON).content("""
            {"name":"","email":"bad-email","password":"123"}
            """)).andExpect(status().isBadRequest());
    }

    @Test
    void getAll_returns200() throws Exception {
        when(service.getAll()).thenReturn(List.of(response()));
        mockMvc.perform(get("/api/customers")).andExpect(status().isOk());
    }

    @Test
    void delete_returns204() throws Exception {
        mockMvc.perform(delete("/api/customers/1")).andExpect(status().isNoContent());
    }

    private CustomerResponseDto response() { CustomerResponseDto d = new CustomerResponseDto(); d.setId(1L); d.setName("Tarun"); d.setEmail("tarun@test.com"); return d; }
}
