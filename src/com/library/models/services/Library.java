package com.library.models.services;

import com.library.models.Book;
import com.library.models.Member;

import java.util.ArrayList;
import java.util.List;

public class Library {

    private List<Book> books;
    private List<Member> members;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    // Add a book
    public void addBook(Book book) {
        books.add(book);
    }

    // List all books
    public List<Book> listBooks() {
        return books;
    }

    // Add a member
    public void addMember(Member member) {
        members.add(member);
    }

    // List all members
    public List<Member> listMembers() {
        return members;
    }

    // Issue a book
    public String issueBook(String bookId, String memberId) {
        Book book = findBookById(bookId);
        if (book == null) return "Book not found.";
        if (book.isIssued()) return "Book is already issued.";

        Member member = findMemberById(memberId);
        if (member == null) return "Member not found.";

        book.setIssued(true);
        member.borrowBook(bookId);

        return "Book issued successfully to " + member.getName();
    }

    // Return a book
    public String returnBook(String bookId, String memberId) {
        Book book = findBookById(bookId);
        if (book == null) return "Book not found.";

        Member member = findMemberById(memberId);
        if (member == null) return "Member not found.";

        if (!member.getBorrowedBookIds().contains(bookId)) {
            return "This member did not borrow this book.";
        }

        book.setIssued(false);
        member.returnBook(bookId);

        return "Book returned successfully by " + member.getName();
    }

    // Helper: find book by ID
    private Book findBookById(String id) {
        for (Book b : books) {
            if (b.getId().equalsIgnoreCase(id)) return b;
        }
        return null;
    }

    // Helper: find member by ID
    private Member findMemberById(String id) {
        for (Member m : members) {
            if (m.getId().equalsIgnoreCase(id)) return m;
        }
        return null;
    }
}
