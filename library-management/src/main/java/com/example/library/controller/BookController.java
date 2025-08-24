package com.example.library.controller;

import com.example.library.model.Book;
import com.example.library.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // 📝 List all books (Thymeleaf View)
    @GetMapping
    public String listBooks(Model model) {
        List<Book> books = bookService.getAllBooks();
        model.addAttribute("books", books);
        return "book-list";
    }

    // 📖 View Book Details
    @GetMapping("/{id}")
    public String bookDetails(@PathVariable Long id, Model model) {
        Book book = bookService.getBookById(id);
        model.addAttribute("book", book);
        return "book-details";
    }

    // ➕ Add Book Form
    @GetMapping("/add")
    public String showAddBookForm(Model model) {
        model.addAttribute("book", new Book());
        return "add-book";
    }

    // ✅ Add Book (Form Submission)
    @PostMapping("/add")
    public String addBook(@ModelAttribute Book book) {
        bookService.addBook(book);
        return "redirect:/books";
    }
//    @PostMapping("/delete/{id}")  // 🔹 Use POST instead of GET for delete
//    public String deleteBook(@PathVariable Long id) {
//        bookService.deleteBook(id);
//        return "redirect:/books";
//    }
    
 // 📚 Get Books by Genre
    @GetMapping("/genre/{genre}")
    public String listBooksByGenre(@PathVariable String genre, Model model) {
        List<Book> books = bookService.searchBooksByGenre(genre);
        model.addAttribute("books", books);
        model.addAttribute("genre", genre);
        return "book-list"; // Reuse same template
    }
    
 // ✍️ Get Books by Author
    @GetMapping("/author/{author}")
    public String listBooksByAuthor(@PathVariable String author, Model model) {
        List<Book> books = bookService.searchBooksByAuthor(author);
        model.addAttribute("books", books);
        model.addAttribute("filterType", "Author");
        model.addAttribute("filterValue", author);
        return "book-list";
    }
}
