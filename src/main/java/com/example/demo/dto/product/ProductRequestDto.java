package com.example.demo.dto.product;

import com.example.demo.entity.enums.ProductStatus;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public class ProductRequestDto {
    @NotBlank(message = "Product name is required")
    @Size(max = 120)
    private String name;

    @Size(max = 1000)
    private String description;

    @NotNull @DecimalMin(value = "0.01")
    private BigDecimal price;

    @NotNull @Min(0)
    private Integer stockQuantity;

    private ProductStatus status = ProductStatus.ACTIVE;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public Integer getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(Integer stockQuantity) { this.stockQuantity = stockQuantity; }
    public ProductStatus getStatus() { return status; }
    public void setStatus(ProductStatus status) { this.status = status; }
}
