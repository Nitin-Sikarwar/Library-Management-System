package com.lms;

import com.lms.models.Book;
import com.lms.models.Member;
import com.lms.services.*;
import com.lms.utils.InputUtil;

public class Main {
    private static BookService bookService = new BookService();
    private static MemberService memberService = new MemberService();
    private static BorrowService borrowService = new BorrowService(bookService, memberService);
    private static FineService fineService = new FineService(borrowService, memberService);

    public static void main(String[] args) {
        System.out.println("=== LIBRARY MANAGEMENT SYSTEM ===");
        
        while (true) {
            showMainMenu();
            int choice = InputUtil.getInt("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    bookManagementMenu();
                    break;
                case 2:
                    memberManagementMenu();
                    break;
                case 3:
                    borrowReturnMenu();
                    break;
                case 4:
                    fineCalculationMenu();
                    break;
                case 5:
                    System.out.println("Thank you for using Library Management System!");
                    InputUtil.closeScanner();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    private static void showMainMenu() {
        System.out.println("\n=== MAIN MENU ===");
        System.out.println("1. Book Management");
        System.out.println("2. Member Management");
        System.out.println("3. Borrow/Return Books");
        System.out.println("4. Calculate Fine");
        System.out.println("5. Exit Program");
    }

    private static void bookManagementMenu() {
        while (true) {
            System.out.println("\n=== BOOK MANAGEMENT ===");
            System.out.println("1. Add Book");
            System.out.println("2. Update Book");
            System.out.println("3. Delete Book");
            System.out.println("4. View Single Book");
            System.out.println("5. View All Books");
            System.out.println("6. Search Books");
            System.out.println("7. Back to Main Menu");
            
            int choice = InputUtil.getInt("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    updateBook();
                    break;
                case 3:
                    deleteBook();
                    break;
                case 4:
                    viewSingleBook();
                    break;
                case 5:
                    bookService.viewAllBooks();
                    break;
                case 6:
                    searchBooks();
                    break;
                case 7:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void memberManagementMenu() {
        while (true) {
            System.out.println("\n=== MEMBER MANAGEMENT ===");
            System.out.println("1. Add Member");
            System.out.println("2. Update Member");
            System.out.println("3. Delete Member");
            System.out.println("4. View Single Member");
            System.out.println("5. View All Members");
            System.out.println("6. Back to Main Menu");
            
            int choice = InputUtil.getInt("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    addMember();
                    break;
                case 2:
                    updateMember();
                    break;
                case 3:
                    deleteMember();
                    break;
                case 4:
                    viewSingleMember();
                    break;
                case 5:
                    memberService.viewAllMembers();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void borrowReturnMenu() {
        while (true) {
            System.out.println("\n=== BORROW/RETURN BOOKS ===");
            System.out.println("1. Borrow Book");
            System.out.println("2. Return Book");
            System.out.println("3. View Borrow History");
            System.out.println("4. Back to Main Menu");
            
            int choice = InputUtil.getInt("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    borrowBook();
                    break;
                case 2:
                    returnBook();
                    break;
                case 3:
                    borrowService.viewBorrowHistory();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void fineCalculationMenu() {
        while (true) {
            System.out.println("\n=== FINE CALCULATION ===");
            System.out.println("1. Calculate Fine for Member");
            System.out.println("2. Generate Fine Report");
            System.out.println("3. Back to Main Menu");
            
            int choice = InputUtil.getInt("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    int memberId = InputUtil.getInt("Enter Member ID: ");
                    fineService.calculateFineForMember(memberId);
                    break;
                case 2:
                    fineService.generateFineReport();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void addBook() {
        int id = InputUtil.getInt("Enter Book ID: ");
        String title = InputUtil.getString("Enter Book Title: ");
        String author = InputUtil.getString("Enter Author: ");
        String genre = InputUtil.getString("Enter Genre: ");
        
        Book book = new Book(id, title, author, genre);
        bookService.addBook(book);
    }

    private static void updateBook() {
        int id = InputUtil.getInt("Enter Book ID to update: ");
        String title = InputUtil.getString("Enter new Title: ");
        String author = InputUtil.getString("Enter new Author: ");
        String genre = InputUtil.getString("Enter new Genre: ");
        
        bookService.updateBook(id, title, author, genre);
    }

    private static void deleteBook() {
        int id = InputUtil.getInt("Enter Book ID to delete: ");
        bookService.deleteBook(id);
    }

    private static void viewSingleBook() {
        int id = InputUtil.getInt("Enter Book ID: ");
        Book book = bookService.findBookById(id);
        if (book != null) {
            System.out.println(book);
        } else {
            System.out.println("Book not found!");
        }
    }

    private static void searchBooks() {
        String query = InputUtil.getString("Enter search term (title/author): ");
        bookService.searchBooks(query);
    }

    private static void addMember() {
        int id = InputUtil.getInt("Enter Member ID: ");
        String name = InputUtil.getString("Enter Member Name: ");
        String email = InputUtil.getString("Enter Email: ");
        
        Member member = new Member(id, name, email);
        memberService.addMember(member);
    }

    private static void updateMember() {
        int id = InputUtil.getInt("Enter Member ID to update: ");
        String name = InputUtil.getString("Enter new Name: ");
        String email = InputUtil.getString("Enter new Email: ");
        
        memberService.updateMember(id, name, email);
    }

    private static void deleteMember() {
        int id = InputUtil.getInt("Enter Member ID to delete: ");
        memberService.deleteMember(id);
    }

    private static void viewSingleMember() {
        int id = InputUtil.getInt("Enter Member ID: ");
        Member member = memberService.findMemberById(id);
        if (member != null) {
            System.out.println(member);
        } else {
            System.out.println("Member not found!");
        }
    }

    private static void borrowBook() {
        int bookId = InputUtil.getInt("Enter Book ID: ");
        int memberId = InputUtil.getInt("Enter Member ID: ");
        borrowService.borrowBook(bookId, memberId);
    }

    private static void returnBook() {
        int bookId = InputUtil.getInt("Enter Book ID: ");
        int memberId = InputUtil.getInt("Enter Member ID: ");
        borrowService.returnBook(bookId, memberId);
    }
}