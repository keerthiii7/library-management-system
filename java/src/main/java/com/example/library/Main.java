package com.example.library;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static void printMenu() {
        System.out.println("\nLibrary Management");
        System.out.println("1. Add book");
        System.out.println("2. Remove book");
        System.out.println("3. List books");
        System.out.println("4. Search books");
        System.out.println("5. Borrow book");
        System.out.println("6. Return book");
        System.out.println("7. Save and exit");
        System.out.print("Choose: ");
    }

    public static void main(String[] args) {
        Library lib = new Library();
        Scanner sc = new Scanner(System.in);
        while (true) {
            printMenu();
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    System.out.print("Title: ");
                    String title = sc.nextLine().trim();
                    System.out.print("Author: ");
                    String author = sc.nextLine().trim();
                    System.out.print("Year: ");
                    int year = 0;
                    try { year = Integer.parseInt(sc.nextLine().trim()); } catch (Exception e) {}
                    System.out.print("ISBN: ");
                    String isbn = sc.nextLine().trim();
                    System.out.print("Copies: ");
                    int copies = 1;
                    try { copies = Integer.parseInt(sc.nextLine().trim()); } catch (Exception e) {}
                    Book b = new Book(title, author, year, isbn, copies);
                    lib.addOrIncrease(b);
                    System.out.println("Book added/updated.");
                    break;
                case "2":
                    System.out.print("ISBN to remove: ");
                    lib.remove(sc.nextLine().trim());
                    System.out.println("Done.");
                    break;
                case "3":
                    Map<String, Book> books = lib.getBooks();
                    if (books.isEmpty()) {
                        System.out.println("No books available.");
                    } else {
                        for (Book bk : books.values()) {
                            System.out.printf("%s — %s (%d) ISBN:%s copies:%d borrowed:%d\n", bk.title, bk.author, bk.year, bk.isbn, bk.copies, bk.borrowers.size());
                        }
                    }
                    break;
                case "4":
                    System.out.print("Search (title/author/isbn): ");
                    String q = sc.nextLine().trim();
                    List<Book> found = lib.search(q);
                    if (found.isEmpty()) System.out.println("No matches.");
                    else for (Book fb : found) System.out.printf("%s — %s (%d) ISBN:%s copies:%d borrowed:%d\n", fb.title, fb.author, fb.year, fb.isbn, fb.copies, fb.borrowers.size());
                    break;
                case "5":
                    System.out.print("ISBN to borrow: ");
                    String bisbn = sc.nextLine().trim();
                    System.out.print("Borrower name: ");
                    String name = sc.nextLine().trim();
                    if (lib.borrow(bisbn, name)) System.out.println("Book borrowed."); else System.out.println("Cannot borrow.");
                    break;
                case "6":
                    System.out.print("ISBN to return: ");
                    String risbn = sc.nextLine().trim();
                    System.out.print("Borrower name (exact): ");
                    String rname = sc.nextLine().trim();
                    if (lib.returnBook(risbn, rname)) System.out.println("Book returned."); else System.out.println("Return failed.");
                    break;
                case "7":
                    lib.save();
                    System.out.println("Saved. Goodbye.");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
