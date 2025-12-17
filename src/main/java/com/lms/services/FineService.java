package com.lms.services;

import com.lms.models.BorrowRecord;
import com.lms.models.Member;
import java.util.List;

public class FineService {
    private static final double FINE_PER_DAY = 10.0;
    private BorrowService borrowService;
    private MemberService memberService;

    public FineService(BorrowService borrowService, MemberService memberService) {
        this.borrowService = borrowService;
        this.memberService = memberService;
    }

    public void calculateFineForMember(int memberId) {
        Member member = memberService.findMemberById(memberId);
        if (member == null) {
            System.out.println("Member not found!");
            return;
        }

        List<BorrowRecord> memberRecords = borrowService.getAllBorrowRecords().stream()
            .filter(record -> record.getMemberId() == memberId && record.isReturned())
            .toList();

        if (memberRecords.isEmpty()) {
            System.out.println("No returned books found for this member.");
            return;
        }

        double totalFine = 0;
        System.out.println("\n=== FINE CALCULATION FOR " + member.getName() + " ===");
        
        for (BorrowRecord record : memberRecords) {
            long daysLate = record.getDaysLate();
            double fine = daysLate * FINE_PER_DAY;
            totalFine += fine;
            
            if (daysLate > 0) {
                System.out.printf("Book ID: %d | Days Late: %d | Fine: ₹%.2f%n", 
                                record.getBookId(), daysLate, fine);
            }
        }

        System.out.printf("\nTotal Fine Amount: ₹%.2f%n", totalFine);
        if (totalFine == 0) {
            System.out.println("No fines applicable. All books returned on time!");
        }
    }

    public void generateFineReport() {
        List<BorrowRecord> allRecords = borrowService.getAllBorrowRecords().stream()
            .filter(record -> record.isReturned() && record.getDaysLate() > 0)
            .toList();

        if (allRecords.isEmpty()) {
            System.out.println("No overdue returns found.");
            return;
        }

        System.out.println("\n=== FINE REPORT ===");
        double totalFines = 0;
        
        for (BorrowRecord record : allRecords) {
            Member member = memberService.findMemberById(record.getMemberId());
            double fine = record.getDaysLate() * FINE_PER_DAY;
            totalFines += fine;
            
            System.out.printf("Member: %s | Book ID: %d | Days Late: %d | Fine: ₹%.2f%n",
                            member.getName(), record.getBookId(), record.getDaysLate(), fine);
        }
        
        System.out.printf("\nTotal Fines Collected: ₹%.2f%n", totalFines);
    }
}