package com.example.demo.mapper;

import com.example.demo.dto.customer.*;
import com.example.demo.dto.product.*;
import com.example.demo.entity.*;

import java.util.stream.Collectors;

public final class DtoMapper {
    private DtoMapper() {}

    public static CustomerResponseDto customer(Customer e) {
        CustomerResponseDto d = new CustomerResponseDto();
        d.setId(e.getId()); d.setName(e.getName()); d.setEmail(e.getEmail());
        d.setPhone(e.getPhone()); d.setAddress(e.getAddress()); d.setStatus(e.getStatus());
        d.setCreatedAt(e.getCreatedAt()); d.setUpdatedAt(e.getUpdatedAt());
        return d;
    }

    public static ProductResponseDto product(Product e) {
        ProductResponseDto d = new ProductResponseDto();
        d.setId(e.getId()); d.setName(e.getName()); d.setDescription(e.getDescription());
        d.setPrice(e.getPrice()); d.setStockQuantity(e.getStockQuantity());
        d.setStatus(e.getStatus()); d.setImageFileName(e.getImageFileName());
        d.setCreatedAt(e.getCreatedAt()); d.setUpdatedAt(e.getUpdatedAt());
        return d;
    }
}
