package com.library.model;

public class Task {
    private String title;
    private String description;
    private String category;
    private String status;
    private int bookId;

    public Task(String title, String description, String category, String status, int bookId) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.status = status;
        this.bookId = bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public String getStatus() {
        return status;
    }

    public int getBookId() {
        return bookId;
    }
}
