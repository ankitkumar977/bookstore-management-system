package com.jlcindia.bookstore.model;


 
import javax.persistence.*;

@Entity
@Table(name = "order_items")
public class OrderItem {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    // Yeh item kis order ka hai
    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;
 
    // Kaunsi book hai
    @ManyToOne
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;
 
    // Kitni quantity
    @Column(nullable = false)
    private Integer quantity;
 
    // Us time book ka price (price baad mein change ho sakta hai)
    @Column(nullable = false)
    private Double price;

    public OrderItem() {};
    
	public OrderItem(Long id, Order order, Book book, Integer quantity, Double price) {
		super();
		this.id = id;
		this.order = order;
		this.book = book;
		this.quantity = quantity;
		this.price = price;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Order getOrder() {
		return order;
	}

	public void setOrder(Order order) {
		this.order = order;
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

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}
    
    
    
    
}