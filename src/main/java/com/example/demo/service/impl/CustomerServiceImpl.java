package com.example.demo.service.impl;

import com.example.demo.dto.customer.*;
import com.example.demo.entity.Customer;
import com.example.demo.entity.enums.CustomerStatus;
import com.example.demo.exception.*;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.service.CustomerService;
import com.example.demo.mapper.DtoMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository repo;
    public CustomerServiceImpl(CustomerRepository repo) { this.repo = repo; }

    @Override
    @Transactional
    public CustomerResponseDto create(CustomerRequestDto dto) {
        if (repo.findByEmail(dto.getEmail()).isPresent())
            throw new DuplicateResourceException("Email already exists");
        Customer e = new Customer();
        copy(dto, e);
        // // In a real production application, store a password hash, not plain text.
        return DtoMapper.customer(repo.save(e));
    }

    @Override @Transactional(readOnly = true)
    public List<CustomerResponseDto> getAll() {
        return repo.findAll().stream().map(DtoMapper::customer).toList();
    }

    @Override @Transactional(readOnly = true)
    public CustomerResponseDto getById(Long id) {
        return DtoMapper.customer(repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + id)));
    }

    @Override @Transactional
    public CustomerResponseDto update(Long id, CustomerRequestDto dto) {
        Customer e = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + id));
        if (!e.getEmail().equals(dto.getEmail()) && repo.findByEmail(dto.getEmail()).isPresent())
            throw new DuplicateResourceException("Email already exists");
        copy(dto, e);
        return DtoMapper.customer(repo.save(e));
    }

    @Override @Transactional
    public void delete(Long id) {
        Customer e = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found: " + id));
        repo.delete(e);
    }

    @Override @Transactional(readOnly = true)
    public List<CustomerResponseDto> searchByName(String name) {
        return repo.searchByName(name).stream().map(DtoMapper::customer).toList();
    }

    @Override @Transactional(readOnly = true)
    public List<CustomerResponseDto> findByStatus(CustomerStatus status) {
        return repo.findByStatus(status).stream().map(DtoMapper::customer).toList();
    }

    private void copy(CustomerRequestDto d, Customer e) {
        e.setName(d.getName()); e.setEmail(d.getEmail()); e.setPassword(d.getPassword());
        e.setPhone(d.getPhone()); e.setAddress(d.getAddress()); e.setStatus(d.getStatus());
    }
}
