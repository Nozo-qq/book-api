
package com.example.bookapi.service;

import com.example.bookapi.exception.BookNotFoundException;
import com.example.bookapi.model.Book;
import com.example.bookapi.repository.BookRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    private final AtomicLong idGenerator = new AtomicLong(1);

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public Book addBook(Book book) {

        if (book.getTitle() == null || book.getTitle().isBlank()) {
            throw new IllegalArgumentException("Book title cannot be empty.");
        }

        if (book.getAuthor() == null || book.getAuthor().isBlank()) {
            throw new IllegalArgumentException("Book author cannot be empty.");
        }

        book.setId(idGenerator.getAndIncrement());

        return bookRepository.save(book);
    }

    @Override
    public void deleteBook(Long id) {
        boolean deleted = bookRepository.deleteById(id);

        if (!deleted) {
            throw new BookNotFoundException(
                    "Book with ID " + id + " was not found."
            );
        }
    }

}
