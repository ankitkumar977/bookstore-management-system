package com.jlcindia.bookstore.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jlcindia.bookstore.model.Cart;
import com.jlcindia.bookstore.service.CartService;

@RestController
@RequestMapping("/api/cart")
public class CartController {
 
    @Autowired
    private CartService cartService;
 
    // GET /api/cart/{userId} - User ka cart dekho
    @GetMapping("/{userId}")
    public ResponseEntity<List<Cart>> getCart(@PathVariable Long userId) {
        return ResponseEntity.ok(cartService.getCartByUserId(userId));
    }
 
    // POST /api/cart/add - Cart mein book add karo
    @PostMapping("/add")
    public ResponseEntity<?> addToCart(@RequestBody Map<String, Object> request) {
        try {
            Long userId = Long.valueOf(request.get("userId").toString());
            Long bookId = Long.valueOf(request.get("bookId").toString());
            Integer quantity = Integer.valueOf(request.get("quantity").toString());
 
            Cart cart = cartService.addToCart(userId, bookId, quantity);
            return ResponseEntity.ok(cart);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
 
    // PUT /api/cart/update/{cartId} - Quantity update karo
    @PutMapping("/update/{cartId}")
    public ResponseEntity<?> updateQuantity(@PathVariable Long cartId,
                                            @RequestBody Map<String, Integer> request) {
        try {
            Integer quantity = request.get("quantity");
            Cart cart = cartService.updateCartQuantity(cartId, quantity);
            return ResponseEntity.ok(cart);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
 
    // DELETE /api/cart/remove/{cartId} - Item remove karo
    @DeleteMapping("/remove/{cartId}")
    public ResponseEntity<?> removeFromCart(@PathVariable Long cartId) {
        cartService.removeFromCart(cartId);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Item cart se remove ho gaya!");
        return ResponseEntity.ok(response);
    }
 
    // DELETE /api/cart/clear/{userId} - Poora cart clear karo
    @DeleteMapping("/clear/{userId}")
    public ResponseEntity<?> clearCart(@PathVariable Long userId) {
        cartService.clearCart(userId);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Cart clear ho gaya!");
        return ResponseEntity.ok(response);
    }
}
 
