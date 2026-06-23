package org.example;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Library {
    private Map<String, Book> books = new HashMap<>();
    private Map<String, Member> members = new HashMap<>();

    // বই যোগ করা
    public void addBook(Book book) {
        books.put(book.getIsbn(), book);
    }

    // স্টুডেন্ট রেজিস্ট্রেশন
    public void registerMember(Member member) {
        members.put(member.getMemberId(), member);
    }

    // স্টুডেন্ট ডিলিট করা
    public boolean deleteMember(String memberId) {
        if (members.containsKey(memberId)) {
            // ডিলিট করার আগে তার নেওয়া সব বই লাইব্রেরিতে ফেরত আনা হচ্ছে
            Member member = members.get(memberId);
            for (Book book : new ArrayList<>(member.getBorrowedBooks())) {
                book.setIssued(false);
            }
            members.remove(memberId);
            return true;
        }
        return false;
    }

    // বই ইস্যু করা
    public boolean issueBook(String isbn, String memberId) {
        Book book = books.get(isbn);
        Member member = members.get(memberId);
        if (book != null && member != null && !book.isIssued()) {
            book.setIssued(true);
            member.borrowBook(book);
            return true;
        }
        return false;
    }

    // বই ফেরত নেওয়া
    public boolean returnBook(String isbn, String memberId) {
        Book book = books.get(isbn);
        Member member = members.get(memberId);
        if (book != null && member != null && book.isIssued() && member.getBorrowedBooks().contains(book)) {
            book.setIssued(false);
            member.returnBook(book);
            return true;
        }
        return false;
    }

    // সব ডেটা একসাথে আউটপুট দেখানো
    public void showLibraryStatus() {
        System.out.println("\n================= LIBRARY CURRENT STATUS =================");
        System.out.println("--- BOOKS IN SYSTEM ---");
        if (books.isEmpty()) System.out.println("No books registered yet.");
        for (Book b : books.values()) {
            System.out.println(b);
        }

        System.out.println("\n--- REGISTERED STUDENTS ---");
        if (members.isEmpty()) System.out.println("No students registered yet.");
        for (Member m : members.values()) {
            System.out.println(m);
        }
        System.out.println("==========================================================\n");
    }
}