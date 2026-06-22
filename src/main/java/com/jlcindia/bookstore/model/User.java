package com.jlcindia.bookstore.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
 
import javax.persistence.*;
 
// @Data = automatically Getter, Setter, toString banata hai
// @Entity = yeh class ek database table hai
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")
public class User {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    // User ka naam
    @Column(nullable = false)
    private String name;
 
    // Email - unique hona chahiye, duplicate nahi chalega
    @Column(nullable = false, unique = true)
    private String email;
 
    // Password - encrypted store hoga
    @Column(nullable = false)
    private String password;
 
    // Role - ADMIN ya USER
    @Column(nullable = false)
    private String role; // "ADMIN" or "USER"
 
    // Phone number
    private String phone;
 
    // Address
    private String address;

	public User() {
		
	}

	public User(Long id, String name, String email, String password, String role, String phone, String address) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.password = password;
		this.role = role;
		this.phone = phone;
		this.address = address;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}
    
    
    
    
    
    
    
    
    
}