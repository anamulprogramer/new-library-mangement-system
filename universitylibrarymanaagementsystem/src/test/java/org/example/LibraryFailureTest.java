package org.example;

import javax.swing.JOptionPane;

public class LibraryFailureTest {
    public static void main(String[] args) {
        Library library = new Library();
        Book book = new Book("978-2", "Clean Code", "Robert C. Martin");
        Member studentA = new Member("STU001", "Anamul");
        Member studentB = new Member("STU002", "Sabbir");

        library.addBook(book);
        library.registerMember(studentA);
        library.registerMember(studentB);

        StringBuilder testResult = new StringBuilder("--- Test 2: Validation Paths ---\n");
        boolean allPassed = true;

        library.issueBook("978-2", "STU001");

        boolean duplicateIssueResult = library.issueBook("978-2", "STU002");
        if (!duplicateIssueResult) {
            testResult.append("[PASS] System correctly blocked double-borrowing!\n");
        } else {
            testResult.append("[FAIL] System allowed two students to take the same book.\n");
            allPassed = false;
        }
        boolean wrongIsbnResult = library.issueBook("000-0", "STU001");
        if (!wrongIsbnResult) {
            testResult.append("[PASS] System correctly rejected invalid Book ID.\n");
        } else {
            testResult.append("[FAIL] System accepted a non-existent Book ID.\n");
            allPassed = false;
        }

        if (allPassed) {
            JOptionPane.showMessageDialog(null, testResult.toString(), "Test 2: Success", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, testResult.toString(), "Test 2: Failed", JOptionPane.ERROR_MESSAGE);
        }
    }
}