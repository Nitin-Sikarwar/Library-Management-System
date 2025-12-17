package com.lms.services;

import com.lms.models.Member;
import java.util.ArrayList;
import java.util.List;

public class MemberService {
    private List<Member> members = new ArrayList<>();

    public boolean addMember(Member member) {
        if (findMemberById(member.getId()) != null) {
            System.out.println("Member with ID " + member.getId() + " already exists!");
            return false;
        }
        members.add(member);
        System.out.println("Member added successfully!");
        return true;
    }

    public boolean updateMember(int id, String name, String email) {
        Member member = findMemberById(id);
        if (member == null) {
            System.out.println("Member not found!");
            return false;
        }
        member.setName(name);
        member.setEmail(email);
        System.out.println("Member updated successfully!");
        return true;
    }

    public boolean deleteMember(int id) {
        Member member = findMemberById(id);
        if (member == null) {
            System.out.println("Member not found!");
            return false;
        }
        members.remove(member);
        System.out.println("Member deleted successfully!");
        return true;
    }

    public Member findMemberById(int id) {
        return members.stream().filter(member -> member.getId() == id).findFirst().orElse(null);
    }

    public void viewAllMembers() {
        if (members.isEmpty()) {
            System.out.println("No members registered.");
            return;
        }
        System.out.println("\n=== ALL MEMBERS ===");
        members.forEach(System.out::println);
    }

    public List<Member> getAllMembers() {
        return new ArrayList<>(members);
    }
}