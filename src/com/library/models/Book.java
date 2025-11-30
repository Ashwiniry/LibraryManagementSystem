package com.library.models;

public class Book {
    private String id;      // e.g., "B001"
    private String title;
    private String author;
    private boolean issued;

    public Book(String id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.issued = false; // default when creating a new book
    }

    // Getters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isIssued() { return issued; }

    // Setters
    public void setId(String id) { this.id = id; }          // optional if ID can change
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setIssued(boolean issued) { this.issued = issued; }

    // toString for display in console
    @Override
    public String toString() {
        return String.format("%s | %s | %s | %s", 
                id, title, author, (issued ? "Issued" : "Available"));
    }
}
