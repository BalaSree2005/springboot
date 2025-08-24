package com.example.library.repository;

import com.example.library.model.Book;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Repository
public class BookRepository {
    private final List<Book> books = new ArrayList<>();
    private final AtomicLong counter = new AtomicLong(5);

    public BookRepository() {
        books.add(new Book(1L, "The Great Gatsby", "F. Scott Fitzgerald", "Classic", 1925));
        books.add(new Book(2L, "To Kill a Mockingbird", "Harper Lee", "Fiction", 1960));
        books.add(new Book(3L, "1984", "George Orwell", "Dystopian", 1949));
        books.add(new Book(4L, "Moby Dick", "Herman Melville", "Adventure", 1851));
    }

    public List<Book> findAll() {
        return books;
    }

    public Book findById(Long id) {
        return books.stream()
                .filter(book -> book.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public List<Book> findByAuthor(String author) {
        return books.stream()
                .filter(book -> book.getAuthor().equalsIgnoreCase(author))
                .collect(Collectors.toList());
    }

    public List<Book> findByGenre(String genre) {
        return books.stream()
                .filter(book -> book.getGenre().equalsIgnoreCase(genre))
                .collect(Collectors.toList());
    }
    
    

    public void addBook(Book book) {
        book.setId(counter.getAndIncrement());
        books.add(book);
    }

//    public void deleteBook(Long id) {
//        books.removeIf(book -> book.getId().equals(id));
//    }
}
