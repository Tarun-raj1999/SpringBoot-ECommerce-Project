package com.example.demo.service.impl;

import com.example.demo.dto.order.*;
import com.example.demo.entity.*;
import com.example.demo.entity.enums.OrderStatus;
import com.example.demo.exception.*;
import com.example.demo.repository.*;
import com.example.demo.service.OrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {
    private final OrderRepository orders;
    private final CustomerRepository customers;
    private final ProductRepository products;

    public OrderServiceImpl(OrderRepository orders, CustomerRepository customers, ProductRepository products) {
        this.orders = orders; this.customers = customers; this.products = products;
    }

    @Override
    @Transactional
    public OrderResponseDto create(OrderRequestDto dto) {
        Customer customer = customers.findById(dto.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + dto.getCustomerId()));

        Order order = new Order();
        order.setCustomer(customer);
        order.setStatus(OrderStatus.CREATED);

        BigDecimal total = BigDecimal.ZERO;
        for (OrderItemRequestDto itemDto : dto.getItems()) {
            Product p = products.findById(itemDto.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + itemDto.getProductId()));
            if (p.getStockQuantity() < itemDto.getQuantity())
                throw new InsufficientStockException("Insufficient stock for product: " + p.getName());

            OrderItem item = new OrderItem();
            item.setOrder(order); item.setProduct(p); item.setQuantity(itemDto.getQuantity());
            item.setUnitPrice(p.getPrice());
            order.getItems().add(item);

            p.setStockQuantity(p.getStockQuantity() - itemDto.getQuantity());
            total = total.add(p.getPrice().multiply(BigDecimal.valueOf(itemDto.getQuantity())));
        }
        order.setTotalAmount(total);
        Order saved = orders.save(order);
        return toDto(saved);
    }

    @Override @Transactional(readOnly = true)
    public List<OrderResponseDto> getAll() {
        return orders.findAll().stream().map(this::toDto).toList();
    }

    @Override @Transactional(readOnly = true)
    public OrderResponseDto getById(Long id) {
        return toDto(orders.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found: " + id)));
    }

    @Override @Transactional
    public OrderResponseDto updateStatus(Long id, OrderStatus status) {
        Order o = orders.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found: " + id));
        o.setStatus(status);
        return toDto(o);
    }

    @Override @Transactional
    public void delete(Long id) {
        Order o = orders.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found: " + id));
        orders.delete(o);
    }

    @Override @Transactional(readOnly = true)
    public List<OrderResponseDto> findOrdersWithTotalAmountGreaterThan(BigDecimal amount) {
        return orders.findOrdersWithTotalAmountGreaterThan(amount).stream().map(this::toDto).toList();
    }

    private OrderResponseDto toDto(Order o) {
        OrderResponseDto d = new OrderResponseDto();
        d.setId(o.getId()); d.setCustomerId(o.getCustomer().getId());
        d.setStatus(o.getStatus()); d.setTotalAmount(o.getTotalAmount());
        d.setCreatedAt(o.getCreatedAt());
        d.setItems(o.getItems().stream().map(i -> {
            OrderItemResponseDto x = new OrderItemResponseDto();
            x.setProductId(i.getProduct().getId()); x.setProductName(i.getProduct().getName());
            x.setQuantity(i.getQuantity()); x.setUnitPrice(i.getUnitPrice());
            return x;
        }).toList());
        return d;
    }
}
