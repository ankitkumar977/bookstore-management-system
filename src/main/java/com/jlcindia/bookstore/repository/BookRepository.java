package com.jlcindia.bookstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jlcindia.bookstore.model.Book;

import java.util.List;
 
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
 
    // Category se books dhundho
    List<Book> findByCategory(String category);
 
    // Title mein search karo (case insensitive)
    List<Book> findByTitleContainingIgnoreCase(String title);
 
    // Author se books dhundho
    List<Book> findByAuthorContainingIgnoreCase(String author);
 
    // Title ya author mein search karo
    List<Book> findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(String title, String author);
}
 