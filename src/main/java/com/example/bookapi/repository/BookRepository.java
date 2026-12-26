package com.example.bookapi.repository;

import com.example.bookapi.model.Book;
import java.util.List;
import java.util.Optional;

public interface BookRepository {

    List<Book> findAll();

    Optional<Book> findById(Long id);

    Book save(Book book);

    boolean deleteById(Long id);
}
