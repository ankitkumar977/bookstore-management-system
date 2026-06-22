package com.jlcindia.bookstore.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jlcindia.bookstore.model.Order;
import com.jlcindia.bookstore.model.User;
import com.jlcindia.bookstore.repository.BookRepository;
import com.jlcindia.bookstore.repository.OrderRepository;
import com.jlcindia.bookstore.repository.UserRepository;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')") // Yeh poora controller sirf Admin ke liye hai
public class AdminController {
 
    @Autowired
    private UserRepository userRepository;
 
    @Autowired
    private BookRepository bookRepository;
 
    @Autowired
    private OrderRepository orderRepository;
 
    // GET /api/admin/dashboard - Dashboard ke liye stats
    @GetMapping("/dashboard")
    public ResponseEntity<Map<String, Object>> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
 
        // Total users
        stats.put("totalUsers", userRepository.count());
 
        // Total books
        stats.put("totalBooks", bookRepository.count());
 
        // Total orders
        stats.put("totalOrders", orderRepository.count());
 
        // Total revenue
        List<Order> allOrders = orderRepository.findAll();
        double totalRevenue = allOrders.stream().mapToDouble(Order::getTotalAmount).sum();
        stats.put("totalRevenue", totalRevenue);
 
        // Pending orders count
        long pendingOrders = allOrders.stream()
                .filter(o -> "PENDING".equals(o.getStatus()))
                .count();
        stats.put("pendingOrders", pendingOrders);
 
        // Recent orders (last 5)
        List<Order> recentOrders = orderRepository.findAll();
        stats.put("recentOrders", recentOrders.size() > 5 ?
                recentOrders.subList(recentOrders.size() - 5, recentOrders.size()) : recentOrders);
 
        return ResponseEntity.ok(stats);
    }
 
    // GET /api/admin/users - Saare users
    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userRepository.findAll());
    }
 
    // DELETE /api/admin/users/{id} - User delete karo
    @DeleteMapping("/users/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", "User delete ho gaya!");
        return ResponseEntity.ok(response);
    }
}