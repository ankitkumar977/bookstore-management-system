package com.jlcindia.bookstore.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jlcindia.bookstore.model.Book;
import com.jlcindia.bookstore.model.Cart;
import com.jlcindia.bookstore.model.User;
import com.jlcindia.bookstore.repository.CartRepository;
import com.jlcindia.bookstore.repository.UserRepository;

@Service
public class CartService {
 
    @Autowired
    private CartRepository cartRepository;
 
    @Autowired
    private UserRepository userRepository;
 
    @Autowired
    private BookService bookService;
 
    // User ka cart dekho
    public List<Cart> getCartByUserId(Long userId) {
        return cartRepository.findByUserId(userId);
    }
 
    // Cart mein book add karo
    public Cart addToCart(Long userId, Long bookId, Integer quantity) {
 
        // Book exist karti hai check karo
        Book book = bookService.getBookById(bookId);
 
        // Stock available hai check karo
        if (book.getStock() < quantity) {
            throw new RuntimeException("Itna stock available nahi hai!");
        }
 
        // Check karo ki yeh book already cart mein hai
        Optional<Cart> existingCart = cartRepository.findByUserIdAndBookId(userId, bookId);
 
        if (existingCart.isPresent()) {
            // Already hai to quantity badha do
            Cart cart = existingCart.get();
            cart.setQuantity(cart.getQuantity() + quantity);
            return cartRepository.save(cart);
        } else {
            // Nahi hai to naya cart item banao
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));
 
            Cart cart = new Cart();
            cart.setUser(user);
            cart.setBook(book);
            cart.setQuantity(quantity);
            return cartRepository.save(cart);
        }
    }
 
    // Cart item ki quantity update karo
    public Cart updateCartQuantity(Long cartId, Integer quantity) {
        Cart cart = cartRepository.findById(cartId)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));
 
        if (quantity <= 0) {
            // Quantity 0 ya less ho to delete kar do
            cartRepository.delete(cart);
            return null;
        }
 
        cart.setQuantity(quantity);
        return cartRepository.save(cart);
    }
 
    // Cart se item remove karo
    public void removeFromCart(Long cartId) {
        cartRepository.deleteById(cartId);
    }
 
    // Poora cart clear karo
    public void clearCart(Long userId) {
        cartRepository.deleteByUserId(userId);
    }
}
 