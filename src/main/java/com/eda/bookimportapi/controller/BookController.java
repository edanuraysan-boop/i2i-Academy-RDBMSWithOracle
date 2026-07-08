package com.eda.bookimportapi.controller;

import com.eda.bookimportapi.dto.BookDto;
import com.eda.bookimportapi.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping("/import")
    public ResponseEntity<String> importBooks(@RequestBody String rawData) {
        try {
            bookService.importBooks(rawData);
            return ResponseEntity.ok("Books imported successfully.");
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<BookDto>> getBooks() {
        try {
            return ResponseEntity.ok(bookService.getBooks());
        } catch (SQLException e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}