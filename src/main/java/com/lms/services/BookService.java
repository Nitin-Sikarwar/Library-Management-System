package com.lms.services;

import com.lms.models.Book;
import java.util.ArrayList;
import java.util.List;

public class BookService {
    private List<Book> books = new ArrayList<>();

    public boolean addBook(Book book) {
        if (findBookById(book.getId()) != null) {
            System.out.println("Book with ID " + book.getId() + " already exists!");
            return false;
        }
        books.add(book);
        System.out.println("Book added successfully!");
        return true;
    }

    public boolean updateBook(int id, String title, String author, String genre) {
        Book book = findBookById(id);
        if (book == null) {
            System.out.println("Book not found!");
            return false;
        }
        book.setTitle(title);
        book.setAuthor(author);
        book.setGenre(genre);
        System.out.println("Book updated successfully!");
        return true;
    }

    public boolean deleteBook(int id) {
        Book book = findBookById(id);
        if (book == null) {
            System.out.println("Book not found!");
            return false;
        }
        books.remove(book);
        System.out.println("Book deleted successfully!");
        return true;
    }

    public Book findBookById(int id) {
        return books.stream().filter(book -> book.getId() == id).findFirst().orElse(null);
    }

    public void viewAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        System.out.println("\n=== ALL BOOKS ===");
        books.forEach(System.out::println);
    }

    public void searchBooks(String query) {
        List<Book> results = books.stream()
            .filter(book -> book.getTitle().toLowerCase().contains(query.toLowerCase()) ||
                           book.getAuthor().toLowerCase().contains(query.toLowerCase()))
            .toList();
        
        if (results.isEmpty()) {
            System.out.println("No books found matching: " + query);
            return;
        }
        System.out.println("\n=== SEARCH RESULTS ===");
        results.forEach(System.out::println);
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }
}