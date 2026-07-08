package com.eda.bookimportapi.dto;

public class BookDto {
    private Long bookId;
    private String title;
    private String authorName;
    private String publisherName;

    public BookDto(Long bookId, String title, String authorName, String publisherName) {
        this.bookId = bookId;
        this.title = title;
        this.authorName = authorName;
        this.publisherName = publisherName;
    }

    public Long getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthorName() { return authorName; }
    public String getPublisherName() { return publisherName; }
}