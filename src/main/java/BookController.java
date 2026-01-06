package com.example.library;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookRepository bookRepository;

    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return bookRepository.save(book);
    }

    @GetMapping
    public List<Book> getAll() {
        return bookRepository.findAll();
    }

    @GetMapping("/{id}")
    public Book getById(@PathVariable Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Book update(@PathVariable Long id, @RequestBody Book details) {
        Book book = bookRepository.findById(id).orElse(null);
        if (book != null) {
            book.setTitle(details.getTitle());
            book.setAuthor(details.getAuthor());
            book.setPublication(details.getPublication());
            book.setPublicationYear(details.getPublicationYear());
            book.setAvailableCopies(details.getAvailableCopies());
            return bookRepository.save(book);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        bookRepository.deleteById(id);
        return "Book Removed!";
    }

    @DeleteMapping
    public String deleteAll() {
        bookRepository.deleteAll();
        return "Library Cleared!";
    }
}