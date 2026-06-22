package com.jlcindia.bookstore.model;

 
import javax.persistence.*;
 

@Entity
@Table(name = "books")
public class Book {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    // Book ka title
    @Column(nullable = false)
    private String title;
 
    // Book ka author
    @Column(nullable = false)
    private String author;
 
    // Book ki price
    @Column(nullable = false)
    private Double price;
 
    // Book ki category (Fiction, Non-Fiction, Science, etc.)
    @Column(nullable = false)
    private String category;
 
    // Book ka description
    @Column(length = 1000)
    private String description;
 
    // Kitni books stock mein hain
    @Column(nullable = false)
    private Integer stock;
 
    // Book ka ISBN number (unique identifier)
    @Column(unique = true)
    private String isbn;
 
    // Book ki cover image ka URL/path
    private String imageUrl;
 
    // Book ka publisher
    private String publisher;
 
    // Publish year
    private Integer publishYear;

    public Book() {};
    
	public Book(Long id, String title, String author, Double price, String category, String description, Integer stock,
			String isbn, String imageUrl, String publisher, Integer publishYear) {
		super();
		this.id = id;
		this.title = title;
		this.author = author;
		this.price = price;
		this.category = category;
		this.description = description;
		this.stock = stock;
		this.isbn = isbn;
		this.imageUrl = imageUrl;
		this.publisher = publisher;
		this.publishYear = publishYear;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Integer getStock() {
		return stock;
	}

	public void setStock(Integer stock) {
		this.stock = stock;
	}

	public String getIsbn() {
		return isbn;
	}

	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	public String getPublisher() {
		return publisher;
	}

	public void setPublisher(String publisher) {
		this.publisher = publisher;
	}

	public Integer getPublishYear() {
		return publishYear;
	}

	public void setPublishYear(Integer publishYear) {
		this.publishYear = publishYear;
	}
    
    
    
    
    
    
}