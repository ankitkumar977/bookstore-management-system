package com.jlcindia.bookstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jlcindia.bookstore.model.Order;

import java.util.List;
 
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
 
    // Ek user ke saare orders nikalo
    List<Order> findByUserIdOrderByOrderDateDesc(Long userId);
 
    // Status se orders dhundho (Admin ke liye)
    List<Order> findByStatus(String status);
}
