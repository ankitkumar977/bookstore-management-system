package com.jlcindia.bookstore.model;


 
import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.List;
 
@Entity
@Table(name = "orders")
public class Order {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    // Kisne order kiya - User ke saath relation
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
 
    // Order ke andar kaunsi books hain
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> orderItems;
 
    // Total amount
    @Column(nullable = false)
    private Double totalAmount;
 
    // Order ka status: PENDING, CONFIRMED, SHIPPED, DELIVERED, CANCELLED
    @Column(nullable = false)
    private String status;
 
    // Delivery address
    @Column(nullable = false)
    private String deliveryAddress;
 
    // Order kab kiya
    private LocalDateTime orderDate;
 
    // Set order date automatically
    @PrePersist
    public void setOrderDate() {
        this.orderDate = LocalDateTime.now();
    }

    public Order() {};
    
	public Order(Long id, User user, List<OrderItem> orderItems, Double totalAmount, String status,
			String deliveryAddress, LocalDateTime orderDate) {
		super();
		this.id = id;
		this.user = user;
		this.orderItems = orderItems;
		this.totalAmount = totalAmount;
		this.status = status;
		this.deliveryAddress = deliveryAddress;
		this.orderDate = orderDate;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public List<OrderItem> getOrderItems() {
		return orderItems;
	}

	public void setOrderItems(List<OrderItem> orderItems) {
		this.orderItems = orderItems;
	}

	public Double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getDeliveryAddress() {
		return deliveryAddress;
	}

	public void setDeliveryAddress(String deliveryAddress) {
		this.deliveryAddress = deliveryAddress;
	}

	public LocalDateTime getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(LocalDateTime orderDate) {
		this.orderDate = orderDate;
	}
    
    
    
}
