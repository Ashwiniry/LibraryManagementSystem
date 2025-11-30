
package com.library.models.services.ui;


import com.library.models.Book;
import com.library.models.Member;
import com.library.models.services.Library;



import java.util.List;
import java.util.Scanner;

public class ConsoleUI<library> {
    private Library library;
    private Scanner scanner;

    public ConsoleUI(Library library) {
        this.library = library;
        scanner = new Scanner(System.in);
    }

    public void start() {
        boolean exit = false;
        while (!exit) {
            printMenu();
            String choice = scanner.nextLine();
            switch (choice) {
                case "1": addBook(); break;
                case "2": listBooks(); break;
                case "3": addMember(); break;
                case "4": listMembers(); break;
                case "5": issueBook(); break;
                case "6": returnBook(); break;
                case "0": exit = true; break;
                default: System.out.println("Invalid choice.");
            }
        }
        System.out.println("Goodbye!");
    }

    private void printMenu() {
        System.out.println("\n--- Library Menu ---");
        System.out.println("1. Add book");
        System.out.println("2. List books");
        System.out.println("3. Add member");
        System.out.println("4. List members");
        System.out.println("5. Issue book");
        System.out.println("6. Return book");
        System.out.println("0. Exit");
        System.out.print("Choose: ");
    }

    private void addBook() {
        System.out.print("Book ID: "); String id = scanner.nextLine();
        System.out.print("Title: "); String title = scanner.nextLine();
        System.out.print("Author: "); String author = scanner.nextLine();
        library.addBook(new Book(id, title, author));
        System.out.println("Book added.");
    }

    private void listBooks() {
        List<Book> books = library.listBooks();
        System.out.println("--- Books ---");
        for (Book b : books) System.out.println(b);
    }

    private void addMember() {
        System.out.print("Member ID: "); String id = scanner.nextLine();
        System.out.print("Name: "); String name = scanner.nextLine();
        library.addMember(new Member(id, name));
        System.out.println("Member added.");
    }

    private void listMembers() {
        List<Member> members = library.listMembers();
        System.out.println("--- Members ---");
        for (Member m : members) System.out.println(m);
    }

    private void issueBook() {
        System.out.print("Book ID: "); String bookId = scanner.nextLine();
        System.out.print("Member ID: "); String memberId = scanner.nextLine();
        System.out.println(library.issueBook(bookId, memberId));
    }

    private void returnBook() {
        System.out.print("Book ID: "); String bookId = scanner.nextLine();
        System.out.print("Member ID: "); String memberId = scanner.nextLine();
        System.out.println(library.returnBook(bookId, memberId));
    }
}
