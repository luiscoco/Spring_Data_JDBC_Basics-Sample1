package com.example.jdbc.domain;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface OrderRepository extends CrudRepository<Order, Long> {

    List<Order> findByCustomer(String customer);

    @Query("SELECT * FROM orders WHERE customer = :customer")
    List<Order> listByCustomer(@Param("customer") String customer);
}
