package com.lms.services;

import com.lms.models.Book;
import com.lms.models.Member;
import com.lms.models.BorrowRecord;
import java.util.ArrayList;
import java.util.List;

public class BorrowService {
    private List<BorrowRecord> borrowRecords = new ArrayList<>();
    private BookService bookService;
    private MemberService memberService;

    public BorrowService(BookService bookService, MemberService memberService) {
        this.bookService = bookService;
        this.memberService = memberService;
    }

    public boolean borrowBook(int bookId, int memberId) {
        Book book = bookService.findBookById(bookId);
        Member member = memberService.findMemberById(memberId);

        if (book == null) {
            System.out.println("Book not found!");
            return false;
        }
        if (member == null) {
            System.out.println("Member not found!");
            return false;
        }
        if (!book.isAvailable()) {
            System.out.println("Book is not available for borrowing!");
            return false;
        }

        book.setAvailable(false);
        borrowRecords.add(new BorrowRecord(bookId, memberId));
        System.out.println("Book borrowed successfully!");
        return true;
    }

    public boolean returnBook(int bookId, int memberId) {
        BorrowRecord record = borrowRecords.stream()
            .filter(r -> r.getBookId() == bookId && r.getMemberId() == memberId && !r.isReturned())
            .findFirst().orElse(null);

        if (record == null) {
            System.out.println("No active borrow record found!");
            return false;
        }

        Book book = bookService.findBookById(bookId);
        book.setAvailable(true);
        record.returnBook();
        System.out.println("Book returned successfully!");
        
        if (record.getDaysLate() > 0) {
            System.out.println("Late return detected! Days late: " + record.getDaysLate());
        }
        return true;
    }

    public void viewBorrowHistory() {
        if (borrowRecords.isEmpty()) {
            System.out.println("No borrow records found.");
            return;
        }
        System.out.println("\n=== BORROW HISTORY ===");
        borrowRecords.forEach(System.out::println);
    }

    public List<BorrowRecord> getAllBorrowRecords() {
        return new ArrayList<>(borrowRecords);
    }
}