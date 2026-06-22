package com.jlcindia.bookstore.dto;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

public class AuthDTO {

    // @Data HATAO - manually getter/setter likho
    public static class RegisterRequest {

        @NotBlank(message = "Name required hai")
        private String name;

        @NotBlank(message = "Email required hai")
        @Email(message = "Valid email daalein")
        private String email;

        @NotBlank(message = "Password required hai")
        @Size(min = 6, message = "Password kam se kam 6 characters ka hona chahiye")
        private String password;

        private String phone;
        private String address;

        // ===== GETTERS =====
        public String getName() { return name; }
        public String getEmail() { return email; }
        public String getPassword() { return password; }
        public String getPhone() { return phone; }
        public String getAddress() { return address; }

        // ===== SETTERS =====
        public void setName(String name) { this.name = name; }
        public void setEmail(String email) { this.email = email; }
        public void setPassword(String password) { this.password = password; }
        public void setPhone(String phone) { this.phone = phone; }
        public void setAddress(String address) { this.address = address; }
    }

    public static class LoginRequest {

        @NotBlank(message = "Email required hai")
        private String email;

        @NotBlank(message = "Password required hai")
        private String password;

        // ===== GETTERS =====
        public String getEmail() { return email; }
        public String getPassword() { return password; }

        // ===== SETTERS =====
        public void setEmail(String email) { this.email = email; }
        public void setPassword(String password) { this.password = password; }
    }

    public static class AuthResponse {

        private String token;
        private String name;
        private String email;
        private String role;
        private Long userId;

        // Constructor
        public AuthResponse(String token, String name, String email,
                            String role, Long userId) {
            this.token = token;
            this.name = name;
            this.email = email;
            this.role = role;
            this.userId = userId;
        }

        // ===== GETTERS =====
        public String getToken() { return token; }
        public String getName() { return name; }
        public String getEmail() { return email; }
        public String getRole() { return role; }
        public Long getUserId() { return userId; }

        // ===== SETTERS =====
        public void setToken(String token) { this.token = token; }
        public void setName(String name) { this.name = name; }
        public void setEmail(String email) { this.email = email; }
        public void setRole(String role) { this.role = role; }
        public void setUserId(Long userId) { this.userId = userId; }
    }
}