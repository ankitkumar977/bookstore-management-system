package com.jlcindia.bookstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jlcindia.bookstore.model.Cart;

import java.util.List;
import java.util.Optional;
 
@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
 
    // Ek user ke saare cart items nikalo
    List<Cart> findByUserId(Long userId);
 
    // Check karo ki same book already cart mein hai
    Optional<Cart> findByUserIdAndBookId(Long userId, Long bookId);
 
    // User ka poora cart delete karo (order place hone ke baad)
    void deleteByUserId(Long userId);
}
 