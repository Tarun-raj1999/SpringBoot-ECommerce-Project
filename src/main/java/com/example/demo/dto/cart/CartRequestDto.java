package com.example.demo.dto.cart;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class CartRequestDto {
    @NotNull private Long customerId;
    @NotEmpty @Valid private List<CartItemRequestDto> items;

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
    public List<CartItemRequestDto> getItems() { return items; }
    public void setItems(List<CartItemRequestDto> items) { this.items = items; }
}
