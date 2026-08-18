package com.example.demo.repository;

import com.example.demo.entity.Customer;
import com.example.demo.entity.enums.CustomerStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
    // // Custom query #1: JPQL query. It uses the entity property "name".
    @org.springframework.data.jpa.repository.Query(
        "select c from Customer c where lower(c.name) like lower(concat('%', :name, '%'))")
    java.util.List<Customer> searchByName(@org.springframework.data.repository.query.Param("name") String name);

    Optional<Customer> findByEmail(String email);

    // // Custom query #5: NamedQuery. Matches the @NamedQuery "Customer.findByStatus"
    // // declared on the Customer entity. Spring Data resolves it by the
    // // EntityName.methodName naming convention, so no @Query is needed here.
    java.util.List<Customer> findByStatus(CustomerStatus status);
}
