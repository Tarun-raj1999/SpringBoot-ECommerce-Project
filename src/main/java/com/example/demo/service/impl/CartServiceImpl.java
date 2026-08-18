package com.example.demo.service.impl;

import com.example.demo.dto.cart.*;
import com.example.demo.entity.*;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.*;
import com.example.demo.service.CartService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class CartServiceImpl implements CartService {
    private final ShoppingCartRepository carts;
    private final CustomerRepository customers;
    private final ProductRepository products;

    public CartServiceImpl(ShoppingCartRepository carts, CustomerRepository customers, ProductRepository products) {
        this.carts = carts; this.customers = customers; this.products = products;
    }

    @Override @Transactional
    public CartResponseDto create(CartRequestDto dto) {
        ShoppingCart cart = new ShoppingCart();
        cart.setCustomer(customers.findById(dto.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found")));
        fill(cart, dto);
        return toDto(carts.save(cart));
    }

    @Override @Transactional(readOnly = true)
    public List<CartResponseDto> getAll() { return carts.findAll().stream().map(this::toDto).toList(); }

    @Override @Transactional(readOnly = true)
    public CartResponseDto getById(Long id) {
        return toDto(carts.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cart not found: " + id)));
    }

    @Override @Transactional
    public CartResponseDto update(Long id, CartRequestDto dto) {
        ShoppingCart cart = carts.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cart not found: " + id));
        cart.getItems().clear();
        cart.setCustomer(customers.findById(dto.getCustomerId()).orElseThrow(() -> new ResourceNotFoundException("Customer not found")));
        fill(cart, dto);
        return toDto(carts.save(cart));
    }

    @Override @Transactional
    public void delete(Long id) {
        ShoppingCart cart = carts.findById(id).orElseThrow(() -> new ResourceNotFoundException("Cart not found: " + id));
        carts.delete(cart);
    }

    private void fill(ShoppingCart cart, CartRequestDto dto) {
        for (CartItemRequestDto x : dto.getItems()) {
            Product p = products.findById(x.getProductId()).orElseThrow(() -> new ResourceNotFoundException("Product not found: " + x.getProductId()));
            CartItem item = new CartItem();
            item.setCart(cart); item.setProduct(p); item.setQuantity(x.getQuantity());
            cart.getItems().add(item);
        }
    }

    private CartResponseDto toDto(ShoppingCart c) {
        CartResponseDto d = new CartResponseDto();
        d.setId(c.getId()); d.setCustomerId(c.getCustomer().getId()); d.setActive(c.getActive()); d.setCreatedAt(c.getCreatedAt());
        d.setItems(c.getItems().stream().map(i -> {
            CartItemResponseDto x = new CartItemResponseDto();
            x.setProductId(i.getProduct().getId()); x.setProductName(i.getProduct().getName());
            x.setQuantity(i.getQuantity()); x.setPrice(i.getProduct().getPrice());
            return x;
        }).toList());
        return d;
    }
}
