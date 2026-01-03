package com.mphasis.ebookstoreapp.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name = "Book_Details")   // 👈 SAME table name as DB
public class Book {

    @Id
    @Column(name = "id")        // 👈 SAME column name
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "book_title")
    private String bookTitle;

    @Column(name = "book_publisher")
    private String bookPublisher;

    @Column(name = "book_isbn")
    private String bookIsbn;

    @Column(name = "book_number_of_pages")
    private int bookNumberOfPages;

    @Column(name = "book_year")
    private int bookYear;

    public Book() {}

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public String getBookPublisher() {
        return bookPublisher;
    }

    public void setBookPublisher(String bookPublisher) {
        this.bookPublisher = bookPublisher;
    }

    public String getBookIsbn() {
        return bookIsbn;
    }

    public void setBookIsbn(String bookIsbn) {
        this.bookIsbn = bookIsbn;
    }

    public int getBookNumberOfPages() {
        return bookNumberOfPages;
    }

    public void setBookNumberOfPages(int bookNumberOfPages) {
        this.bookNumberOfPages = bookNumberOfPages;
    }

    public int getBookYear() {
        return bookYear;
    }

    public void setBookYear(int bookYear) {
        this.bookYear = bookYear;
    }
}