package com.example.demo.repository;

import com.example.demo.entity.Product;
import com.example.demo.entity.enums.ProductStatus;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    // // Custom query #2: JPQL query to find products within a price range.
    @Query("select p from Product p where p.price between :minPrice and :maxPrice order by p.price")
    List<Product> findProductsByPriceRange(@Param("minPrice") BigDecimal minPrice,
                                           @Param("maxPrice") BigDecimal maxPrice);

    // // Custom query #3: Native SQL query. Native means the SQL is written for the database.
    @Query(value = "select * from products where stock_quantity > :stock", nativeQuery = true)
    List<Product> findProductsWithStockGreaterThan(@Param("stock") Integer stock);

    List<Product> findByStatus(ProductStatus status);

    List<Product> findActiveProducts();
}
