package com.mphasis.ebookstoreapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.mphasis.ebookstoreapp.entity.Book;
import com.mphasis.ebookstoreapp.repository.BookStoreRepository;

@Service
public class BookStoreService {

    private final BookStoreRepository repository;

    public BookStoreService(BookStoreRepository repository) {
        this.repository = repository;
    }

    public Book addBook(Book book) {
        return repository.save(book);
    }

    public Book updateBook(Book book) {
        return repository.save(book);
    }

    public List<Book> getAllBooks() {
        return repository.findAll();
    }

    public Optional<Book> getBookById(Long id) {
        return repository.findById(id);
    }

    public void deleteBookById(Long id) {
        repository.deleteById(id);
    }

    public List<Book> getBooksByTitle(String title) {
        return repository.findByBookTitle(title);
    }

    public List<Book> getBooksByPublisher(String publisher) {
        return repository.findByBookPublisherLike("%" + publisher + "%");
    }

    public List<Book> getBooksByYear(int year) {
        return repository.findByBookYear(year);
    }
}
