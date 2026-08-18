package com.example.demo.service.impl;

import com.example.demo.dto.product.*;
import com.example.demo.entity.Product;
import com.example.demo.exception.*;
import com.example.demo.mapper.DtoMapper;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.*;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {
    private final ProductRepository repo;
    private final Path storage;

    public ProductServiceImpl(ProductRepository repo, @Value("${app.file-storage:uploads}") String storagePath) {
        this.repo = repo;
        this.storage = Paths.get(storagePath).toAbsolutePath().normalize();
        try { Files.createDirectories(storage); }
        catch (IOException e) { throw new FileStorageException("Could not create upload directory", e); }
    }

    @Override @Transactional
    public ProductResponseDto create(ProductRequestDto dto) {
        Product p = new Product();
        copy(dto, p);
        return DtoMapper.product(repo.save(p));
    }

    @Override @Transactional(readOnly = true)
    public List<ProductResponseDto> getAll() {
        return repo.findAll().stream().map(DtoMapper::product).toList();
    }

    @Override @Transactional(readOnly = true)
    public ProductResponseDto getById(Long id) {
        return DtoMapper.product(repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id)));
    }

    @Override @Transactional
    public ProductResponseDto update(Long id, ProductRequestDto dto) {
        Product p = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));
        copy(dto, p);
        return DtoMapper.product(repo.save(p));
    }

    @Override @Transactional
    public void delete(Long id) {
        Product p = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));
        repo.delete(p);
    }

    @Override @Transactional
    public ProductResponseDto uploadImage(Long id, MultipartFile file) {
        Product p = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));
        if (file == null || file.isEmpty()) throw new FileStorageException("Image file is empty");
        String original = file.getOriginalFilename() == null ? "image" : file.getOriginalFilename();
        String safeName = id + "_" + System.currentTimeMillis() + "_" +
                original.replaceAll("[^a-zA-Z0-9._-]", "_");
        try {
            Files.copy(file.getInputStream(), storage.resolve(safeName), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new FileStorageException("Could not store image", e);
        }
        p.setImageFileName(safeName);
        return DtoMapper.product(repo.save(p));
    }

    @Override @Transactional(readOnly = true)
    public byte[] downloadImage(Long id) {
        Product p = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + id));
        if (p.getImageFileName() == null) throw new ResourceNotFoundException("Product has no image");
        try {
            return Files.readAllBytes(storage.resolve(p.getImageFileName()).normalize());
        } catch (IOException e) {
            throw new FileStorageException("Could not read image", e);
        }
    }

    @Override @Transactional(readOnly = true)
    public List<ProductResponseDto> findByPriceRange(BigDecimal min, BigDecimal max) {
        return repo.findProductsByPriceRange(min, max).stream().map(DtoMapper::product).toList();
    }

    private void copy(ProductRequestDto d, Product p) {
        p.setName(d.getName()); p.setDescription(d.getDescription());
        p.setPrice(d.getPrice()); p.setStockQuantity(d.getStockQuantity());
        p.setStatus(d.getStatus());
    }
}
