package com.example.library;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Library {
    private Map<String, Book> books = new HashMap<>();
    private static final Path DATA_DIR = Paths.get("data");
    private static final Path DATA_FILE = DATA_DIR.resolve("library_data.txt");

    public Library() {
        load();
    }

    public void load() {
        try {
            if (!Files.exists(DATA_FILE)) return;
            List<String> lines = Files.readAllLines(DATA_FILE, StandardCharsets.UTF_8);
            for (String l : lines) {
                if (l.trim().isEmpty()) continue;
                try {
                    Book b = Book.fromLine(l);
                    books.put(b.isbn, b);
                } catch (Exception ex) {
                    // skip malformed
                }
            }
        } catch (IOException e) {
            // ignore
        }
    }

    public void save() {
        try {
            if (!Files.exists(DATA_DIR)) Files.createDirectories(DATA_DIR);
            List<String> out = new ArrayList<>();
            for (Book b : books.values()) out.add(b.toLine());
            Files.write(DATA_FILE, out, StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.err.println("Failed to save data: " + e.getMessage());
        }
    }

    public Map<String, Book> getBooks() { return books; }

    public void addOrIncrease(Book b) {
        if (b.isbn == null || b.isbn.isEmpty()) return;
        if (books.containsKey(b.isbn)) {
            Book ex = books.get(b.isbn);
            ex.copies += b.copies;
        } else {
            books.put(b.isbn, b);
        }
    }

    public void remove(String isbn) {
        books.remove(isbn);
    }

    public List<Book> search(String q) {
        q = q == null ? "" : q.toLowerCase();
        List<Book> res = new ArrayList<>();
        for (Book b : books.values()) {
            if (b.title.toLowerCase().contains(q) || b.author.toLowerCase().contains(q) || b.isbn.toLowerCase().contains(q)) {
                res.add(b);
            }
        }
        return res;
    }

    public boolean borrow(String isbn, String name) {
        Book b = books.get(isbn);
        if (b == null) return false;
        int available = b.copies - b.borrowers.size();
        if (available <= 0) return false;
        b.borrowers.add(name);
        return true;
    }

    public boolean returnBook(String isbn, String name) {
        Book b = books.get(isbn);
        if (b == null) return false;
        return b.borrowers.remove(name);
    }
}
