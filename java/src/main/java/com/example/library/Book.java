package com.example.library;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Book {
    public String title;
    public String author;
    public int year;
    public String isbn;
    public int copies;
    public List<String> borrowers = new ArrayList<>();

    public Book() {}

    public Book(String title, String author, int year, String isbn, int copies) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.isbn = isbn;
        this.copies = copies;
    }

    // Simple pipe-delimited persistence. Borrowers are semicolon-separated.
    public String toLine() {
        String safeTitle = title == null ? "" : title.replace("|", " ");
        String safeAuthor = author == null ? "" : author.replace("|", " ");
        String borrowersPart = borrowers.stream()
                .map(s -> s.replace(";", " "))
                .collect(Collectors.joining(";"));
        return String.format("%s|%s|%d|%s|%d|%s", safeTitle, safeAuthor, year, isbn == null ? "" : isbn, copies, borrowersPart);
    }

    public static Book fromLine(String line) {
        String[] parts = line.split("\\|", -1);
        Book b = new Book();
        b.title = parts.length > 0 ? parts[0] : "";
        b.author = parts.length > 1 ? parts[1] : "";
        b.year = parts.length > 2 && !parts[2].isEmpty() ? Integer.parseInt(parts[2]) : 0;
        b.isbn = parts.length > 3 ? parts[3] : "";
        b.copies = parts.length > 4 && !parts[4].isEmpty() ? Integer.parseInt(parts[4]) : 1;
        if (parts.length > 5 && !parts[5].isEmpty()) {
            b.borrowers = Arrays.asList(parts[5].split(";"));
        }
        return b;
    }
}
