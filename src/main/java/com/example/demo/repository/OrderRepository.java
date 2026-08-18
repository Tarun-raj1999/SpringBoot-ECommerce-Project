package com.example.demo.repository;

import com.example.demo.entity.Order;
import com.example.demo.entity.enums.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.math.BigDecimal;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByStatus(OrderStatus status);

    // // The Order entity has a Customer relationship, not a persistent customerId field.
    // // JPQL navigates through the relationship: Order -> customer -> id.
    @Query("select o from Order o where o.customer.id = :customerId")
    List<Order> findByCustomerId(@Param("customerId") Long customerId);

    // // Custom query #4: Native SQL query on the orders table.
    @Query(value = "select * from orders where total_amount > :amount order by total_amount desc", nativeQuery = true)
    List<Order> findOrdersWithTotalAmountGreaterThan(@Param("amount") BigDecimal amount);
}
