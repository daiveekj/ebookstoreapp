package com.mphasis.ebookstoreapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mphasis.ebookstoreapp.entity.Book;

public interface BookStoreRepository extends JpaRepository<Book, Long> {

    List<Book> findByBookTitle(String bookTitle);
    List<Book> findByBookPublisherLike(String bookPublisher);
    List<Book> findByBookYear(int bookYear);
}
