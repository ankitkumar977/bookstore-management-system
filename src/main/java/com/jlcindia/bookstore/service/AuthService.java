package com.jlcindia.bookstore.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.jlcindia.bookstore.dto.AuthDTO;
import com.jlcindia.bookstore.model.User;
import com.jlcindia.bookstore.repository.UserRepository;
import com.jlcindia.bookstore.security.JwtUtil;

@Service
public class AuthService {
 
    @Autowired
    private UserRepository userRepository;
 
    @Autowired
    private PasswordEncoder passwordEncoder;
 
    @Autowired
    private JwtUtil jwtUtil;
 
    @Autowired
    private AuthenticationManager authenticationManager;
 
    // Register - naya user banana
    public AuthDTO.AuthResponse register(AuthDTO.RegisterRequest request) {
 
        // Check karo ki email already exist karti hai
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Yeh email already registered hai!");
        }
 
        // Naya user banao
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        // Password encrypt karke save karo - kabhi bhi plain text mein mat save karo
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("USER"); // Default role USER hoga
        user.setPhone(request.getPhone());
        user.setAddress(request.getAddress());
 
        // Database mein save karo
        User savedUser = userRepository.save(user);
 
        // JWT token banao
        String token = jwtUtil.generateToken(savedUser.getEmail(), savedUser.getRole());
 
        return new AuthDTO.AuthResponse(token, savedUser.getName(),
                savedUser.getEmail(), savedUser.getRole(), savedUser.getId());
    }
 
    // Login - existing user ka login
    public AuthDTO.AuthResponse login(AuthDTO.LoginRequest request) {
 
        // Spring Security se authenticate karo - agar wrong password hua to exception aayega
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );
 
        // Database se user nikalo
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));
 
        // JWT token banao
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole());
 
        return new AuthDTO.AuthResponse(token, user.getName(),
                user.getEmail(), user.getRole(), user.getId());
    }
}