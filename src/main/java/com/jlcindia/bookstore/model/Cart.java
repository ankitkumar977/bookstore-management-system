package com.jlcindia.bookstore.model;


import javax.persistence.*;
 

@Entity
@Table(name = "cart")
public class Cart {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    // Kis user ka cart hai
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
 
    // Kaunsi book cart mein hai
    @ManyToOne
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;
 
    // Kitni quantity
    @Column(nullable = false)
    private Integer quantity;

    public Cart() {};
    
    
	public Cart(Long id, User user, Book book, Integer quantity) {
		super();
		this.id = id;
		this.user = user;
		this.book = book;
		this.quantity = quantity;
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


	public Book getBook() {
		return book;
	}


	public void setBook(Book book) {
		this.book = book;
	}


	public Integer getQuantity() {
		return quantity;
	}


	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
    
    
    
    
    
}