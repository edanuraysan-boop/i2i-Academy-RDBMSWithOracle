package com.eda.bookimportapi.service;

import com.eda.bookimportapi.dto.BookDto;
import com.eda.bookimportapi.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public void importBooks(String rawData) throws SQLException {
        String[] books = rawData.split(";");

        for (String book : books) {
            String[] parts = book.split("\\|");

            if (parts.length == 3) {
                String title = parts[0].trim();
                String author = parts[1].trim();
                String publisher = parts[2].trim();

                bookRepository.insertBook(title, author, publisher);
            }
        }
    }

    public List<BookDto> getBooks() throws SQLException {
        return bookRepository.getBooks();
    }
}