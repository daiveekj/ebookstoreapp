package com.mphasis.ebookstoreapp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mphasis.ebookstoreapp.entity.Book;
import com.mphasis.ebookstoreapp.service.BookStoreService;

@RestController
@RequestMapping("/books")
public class BookStoreRestController {

    private final BookStoreService service;

    public BookStoreRestController(BookStoreService service) {
        this.service = service;
    }

    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return service.addBook(book);
    }

    @PutMapping
    public Book updateBook(@RequestBody Book book) {
        return service.updateBook(book);
    }

    @GetMapping
    public List<Book> getAllBooks(@RequestParam(required = false) Integer year) {
        if (year != null) {
            return service.getBooksByYear(year);
        }
        return service.getAllBooks();
    }

    @GetMapping("/{book_id}")
    public Book getBookById(@PathVariable("book_id") Long id) {
        return service.getBookById(id).orElse(null);
    }

    @DeleteMapping("/{book_id}")
    public String deleteBook(@PathVariable("book_id") Long id) {
        service.deleteBookById(id);
        return "Book deleted successfully";
    }

    @GetMapping("/title/{book_title}")
    public List<Book> getBooksByTitle(@PathVariable("book_title") String title) {
        return service.getBooksByTitle(title);
    }

    @GetMapping("/publisher/{book_publisher}")
    public List<Book> getBooksByPublisher(@PathVariable("book_publisher") String publisher) {
        return service.getBooksByPublisher(publisher);
    }
}