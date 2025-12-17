package com.lms.models;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class BorrowRecord {
    private int bookId;
    private int memberId;
    private LocalDate borrowDate;
    private LocalDate returnDate;
    private boolean isReturned;

    public BorrowRecord(int bookId, int memberId) {
        this.bookId = bookId;
        this.memberId = memberId;
        this.borrowDate = LocalDate.now();
        this.isReturned = false;
    }

    public int getBookId() { return bookId; }
    public int getMemberId() { return memberId; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public boolean isReturned() { return isReturned; }

    public void returnBook() {
        this.returnDate = LocalDate.now();
        this.isReturned = true;
    }

    public long getDaysLate() {
        if (returnDate == null) return 0;
        LocalDate dueDate = borrowDate.plusDays(14); // 14 days borrowing period
        return returnDate.isAfter(dueDate) ? ChronoUnit.DAYS.between(dueDate, returnDate) : 0;
    }

    @Override
    public String toString() {
        return String.format("Book ID: %d | Member ID: %d | Borrow Date: %s | Return Date: %s | Returned: %s", 
                           bookId, memberId, borrowDate, 
                           returnDate != null ? returnDate : "Not Returned", isReturned);
    }
}