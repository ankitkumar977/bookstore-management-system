package com.jlcindia.bookstore.service;

import java.util.ArrayList;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jlcindia.bookstore.model.Cart;
import com.jlcindia.bookstore.model.Order;
import com.jlcindia.bookstore.model.OrderItem;
import com.jlcindia.bookstore.model.User;
import com.jlcindia.bookstore.repository.CartRepository;
import com.jlcindia.bookstore.repository.OrderRepository;
import com.jlcindia.bookstore.repository.UserRepository;

@Service
public class OrderService {
 
    @Autowired
    private OrderRepository orderRepository;
 
    @Autowired
    private CartRepository cartRepository;
 
    @Autowired
    private UserRepository userRepository;
 
    @Autowired
    private BookService bookService;
 
    // Cart se order place karo
    // @Transactional = agar kuch bhi fail hua to poora rollback ho jayega
    @Transactional
    public Order placeOrder(Long userId, String deliveryAddress) {
 
        // User ka cart nikalo
        List<Cart> cartItems = cartRepository.findByUserId(userId);
 
        if (cartItems.isEmpty()) {
            throw new RuntimeException("Cart khaali hai! Pehle books add karein.");
        }
 
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
 
        // Order banao
        Order order = new Order();
        order.setUser(user);
        order.setStatus("PENDING");
        order.setDeliveryAddress(deliveryAddress);
 
        // Order Items banao aur total calculate karo
        List<OrderItem> orderItems = new ArrayList<>();
        double total = 0;
 
        for (Cart cartItem : cartItems) {
            // Stock check karo aur reduce karo
            bookService.updateStock(cartItem.getBook().getId(), cartItem.getQuantity());
 
            // Order Item banao
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setBook(cartItem.getBook());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(cartItem.getBook().getPrice());
            orderItems.add(orderItem);
 
            // Total calculate karo
            total += cartItem.getBook().getPrice() * cartItem.getQuantity();
        }
 
        order.setOrderItems(orderItems);
        order.setTotalAmount(total);
 
        // Order save karo
        Order savedOrder = orderRepository.save(order);
 
        // Cart clear karo
        cartRepository.deleteByUserId(userId);
 
        return savedOrder;
    }
 
    // User ke saare orders dekho
    public List<Order> getOrdersByUserId(Long userId) {
        return orderRepository.findByUserIdOrderByOrderDateDesc(userId);
    }
 
    // Admin - saare orders dekho
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
 
    // Order status update karo (Admin only)
    public Order updateOrderStatus(Long orderId, String status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        order.setStatus(status);
        return orderRepository.save(order);
    }
 
    // Single order dekho
    public Order getOrderById(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }
}