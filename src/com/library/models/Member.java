package com.library.models;

import java.util.ArrayList;
import java.util.List;

public class Member {
    private String id; // e.g., "M001"
    private String name;
    private List<String> borrowedBookIds;

    public Member(String id, String name) {
        this.id = id;
        this.name = name;
        this.borrowedBookIds = new ArrayList<>();
    }

    // Getters
    public String getId() { return id; }
    public String getName() { return name; }
    public List<String> getBorrowedBookIds() { return borrowedBookIds; }

    // Borrow a book
    public void borrowBook(String bookId) {
        if (!borrowedBookIds.contains(bookId)) {
            borrowedBookIds.add(bookId);
        }
    }

    // Return a book
    public void returnBook(String bookId) {
        borrowedBookIds.remove(bookId);
    }

    @Override
    public String toString() {
        return String.format("%s | %s | Borrowed: %d", 
                id, name, borrowedBookIds.size());
    }
}
