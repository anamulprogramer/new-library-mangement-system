package org.example;

import javax.swing.JOptionPane;

public class LibrarySuccessTest {
    public static void main(String[] args) {
        Library library = new Library();
        Book book = new Book("978-1", "Java Programming", "Anamul");
        Member student = new Member("STU001", "Rahman");

        library.addBook(book);
        library.registerMember(student);

        StringBuilder testResult = new StringBuilder("--- Test 1: Success Paths ---\n");
        boolean allPassed = true;

        boolean issueResult = library.issueBook("978-1", "STU001");
        if (issueResult && book.isIssued() && student.getBorrowedBooks().contains(book)) {
            testResult.append("[PASS] Book successfully issued to student.\n");
        } else {
            testResult.append("[FAIL] Book issuing failed.\n");
            allPassed = false;
        }

        boolean returnResult = library.returnBook("978-1", "STU001");
        if (returnResult && !book.isIssued() && !student.getBorrowedBooks().contains(book)) {
            testResult.append("[PASS] Book successfully returned to library.\n");
        } else {
            testResult.append("[FAIL] Book returning failed.\n");
            allPassed = false;
        }

        if (allPassed) {
            JOptionPane.showMessageDialog(null, testResult.toString(), "Test 1: Success", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, testResult.toString(), "Test 1: Failed", JOptionPane.ERROR_MESSAGE);
        }
    }
}