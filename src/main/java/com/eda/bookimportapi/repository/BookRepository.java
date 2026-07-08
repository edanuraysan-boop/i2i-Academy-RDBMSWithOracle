package com.eda.bookimportapi.repository;

import com.eda.bookimportapi.dto.BookDto;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class BookRepository {

    private final DataSource dataSource;

    public BookRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public void insertBook(String title, String author, String publisher) throws SQLException {

        Connection conn = dataSource.getConnection();

        CallableStatement stmt = conn.prepareCall(
                "{call BOOK_OPERATIONS.INSERT_BOOK(?,?,?)}"
        );

        stmt.setString(1, title);
        stmt.setString(2, author);
        stmt.setString(3, publisher);

        stmt.execute();

        stmt.close();
        conn.close();
    }

    public List<BookDto> getBooks() throws SQLException {

        List<BookDto> books = new ArrayList<>();

        Connection conn = dataSource.getConnection();

        CallableStatement stmt = conn.prepareCall(
                "{call BOOK_OPERATIONS.GET_BOOKS(?)}"
        );

        stmt.registerOutParameter(1, Types.REF_CURSOR);

        stmt.execute();

        ResultSet rs = (ResultSet) stmt.getObject(1);

        while (rs.next()) {

            books.add(new BookDto(
                    rs.getLong("BOOK_ID"),
                    rs.getString("TITLE"),
                    rs.getString("AUTHOR_NAME"),
                    rs.getString("PUBLISHER_NAME")
            ));

        }

        rs.close();
        stmt.close();
        conn.close();

        return books;
    }

}