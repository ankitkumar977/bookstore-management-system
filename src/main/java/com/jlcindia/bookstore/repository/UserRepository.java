package com.jlcindia.bookstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jlcindia.bookstore.model.User;

import java.util.Optional;
 
// JpaRepository se extend karne par automatically CRUD methods mil jaati hain
// Humhe alag se save(), findAll(), findById(), delete() likhne ki zaroorat nahi
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
 
    // Email se user dhundho - login ke liye use hoga
    Optional<User> findByEmail(String email);
 
    // Check karo ki email already exist karti hai ya nahi
    boolean existsByEmail(String email);
}
 
