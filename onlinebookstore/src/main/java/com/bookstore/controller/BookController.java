package com.bookstore.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.bookstore.model.Book;
import com.bookstore.service.BookService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/books")
public class BookController {

    @Autowired
    private BookService service;

    // GET ALL BOOKS
    @GetMapping
    public List<Book> getAllBooks() {
        return service.getAllBooks();
    }

    // GET BOOK BY ID
    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Integer id) {
        return service.getBookById(id);
    }

    // ADD BOOK
    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return service.saveBook(book);
    }

    // UPDATE BOOK
    @PutMapping("/{id}")
    public Book updateBook(@PathVariable Integer id,
                           @RequestBody Book book) {
        book.setId(id);
        return service.saveBook(book);
    }

    // DELETE BOOK
    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable Integer id) {
        service.deleteBook(id);
        return "Book deleted successfully";
    }
}
