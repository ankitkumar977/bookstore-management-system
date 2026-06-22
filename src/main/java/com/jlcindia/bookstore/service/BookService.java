package com.jlcindia.bookstore.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jlcindia.bookstore.model.Book;
import com.jlcindia.bookstore.repository.BookRepository;

@Service
public class BookService {
 
    @Autowired
    private BookRepository bookRepository;
 
    // Saari books laao
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
 
    // ID se ek book laao
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book nahi mili ID: " + id));
    }
 
    // Nai book add karo (Admin only)
    public Book addBook(Book book) {
        return bookRepository.save(book);
    }
 
    // Book update karo (Admin only)
    public Book updateBook(Long id, Book bookDetails) {
        // Pehle check karo ki book exist karti hai
        Book book = getBookById(id);
 
        // Updated values set karo
        book.setTitle(bookDetails.getTitle());
        book.setAuthor(bookDetails.getAuthor());
        book.setPrice(bookDetails.getPrice());
        book.setCategory(bookDetails.getCategory());
        book.setDescription(bookDetails.getDescription());
        book.setStock(bookDetails.getStock());
        book.setIsbn(bookDetails.getIsbn());
        book.setImageUrl(bookDetails.getImageUrl());
        book.setPublisher(bookDetails.getPublisher());
        book.setPublishYear(bookDetails.getPublishYear());
 
        return bookRepository.save(book);
    }
 
    // Book delete karo (Admin only)
    public void deleteBook(Long id) {
        // Pehle check karo ki book exist karti hai
        Book book = getBookById(id);
        bookRepository.delete(book);
    }
 
    // Category se books dhundho
    public List<Book> getBooksByCategory(String category) {
        return bookRepository.findByCategory(category);
    }
 
    // Title ya author se search karo
    public List<Book> searchBooks(String keyword) {
        return bookRepository.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(keyword, keyword);
    }
 
    // Stock update karo (order place hone ke baad)
    public void updateStock(Long bookId, int quantity) {
        Book book = getBookById(bookId);
        if (book.getStock() < quantity) {
            throw new RuntimeException("Book '" + book.getTitle() + "' ka stock kam hai!");
        }
        book.setStock(book.getStock() - quantity);
        bookRepository.save(book);
    }
}
 