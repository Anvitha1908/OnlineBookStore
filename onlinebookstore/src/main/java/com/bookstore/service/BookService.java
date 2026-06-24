package com.bookstore.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bookstore.model.Book;
import com.bookstore.repository.BookRepository;

@Service
public class BookService {

    @Autowired
    private BookRepository repository;

    // GET ALL BOOKS
    public List<Book> getAllBooks() {
        return repository.findAll();
    }

    // GET BY ID
    public Book getBookById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    // ADD OR UPDATE BOOK
    public Book saveBook(Book book) {
        return repository.save(book);
    }

    // DELETE BOOK
    public void deleteBook(Integer id) {
        repository.deleteById(id);
    }
}