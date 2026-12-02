package com.example.mvctesting.service;

import com.example.mvctesting.model.Book;
import com.example.mvctesting.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    public Optional<Book> findById(Long id) {
        return bookRepository.findById(id);
    }

    public Book create(Book book) {
        book.setId(null);
        return bookRepository.save(book);
    }

    public Optional<Book> update(Long id, Book changes) {
        return bookRepository.findById(id).map(book -> {
            book.setTitle(changes.getTitle());
            book.setAuthor(changes.getAuthor());
            book.setIsbn(changes.getIsbn());
            return bookRepository.save(book);
        });
    }

    public boolean delete(Long id) {
        if (!bookRepository.existsById(id)) {
            return false;
        }

        bookRepository.deleteById(id);
        return true;
    }
}