package com.library.models.services.ui.storage;

import com.library.models.Book;
import com.library.models.Member;
import java.io.*;
import java.nio.file.*;
import java.util.List;

public class Storage {
    private static final String BOOKS_FILE = "data/books.csv";
    private static final String MEMBERS_FILE = "data/members.csv";

    public static void saveBooks(List<Book> books) {
        try {
            Files.createDirectories(Paths.get("data"));
            BufferedWriter bw = new BufferedWriter(new FileWriter(BOOKS_FILE));
            for (Book b : books) {
                bw.write(String.join(",", b.getId(), escape(b.getTitle()), escape(b.getAuthor()), String.valueOf(b.isIssued())));
                bw.newLine();
            }
            bw.close();
        } catch (IOException e) { e.printStackTrace(); }
    }

    public static void saveMembers(List<Member> members) {
        try {
            Files.createDirectories(Paths.get("data"));
            BufferedWriter bw = new BufferedWriter(new FileWriter(MEMBERS_FILE));
            for (Member m : members) {
                String books = String.join(";", m.getBorrowedBookIds());
                bw.write(String.join(",", m.getId(), escape(m.getName()), books));
                bw.newLine();
            }
            bw.close();
        } catch (IOException e) { e.printStackTrace(); }
    }

    private static String escape(String s) {
        return s.replace(",", ";");
    }

    // Loading methods left as exercise — you can parse CSV lines and re-create objects and add to Library
}
