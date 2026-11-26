
import java.util.*;

public class Library extends LibraryOperations {

    // Required Collections
    private ArrayList<Book> bookList = new ArrayList<>();
    private ArrayList<LibraryMember> members = new ArrayList<>();

    private HashMap<Integer, Book> bookMap = new HashMap<>();

    private LinkedHashMap<Integer, IssueRecord> issueRecords =
            new LinkedHashMap<>();

    private HashSet<Integer> issuedBookIds = new HashSet<>();

    private int nextMemberId = 1001;
    private int nextIssueId = 1;

    // 1. Add Book
    @Override
    public void addBook(Book book) {

        if (bookMap.containsKey(book.getBookId())) {
            System.out.println("Book ID Already Exists!");
            return;
        }

        if (book.getAvailableCopies() < 0) {
            System.out.println("Copies cannot be negative!");
            return;
        }

        bookList.add(book);
        bookMap.put(book.getBookId(), book);

        System.out.println("Book Added Successfully!");
    }

    // 2. Display All Books
    @Override
    public void displayBooks() {

        if (bookList.isEmpty()) {
            System.out.println("No Books Available!");
            return;
        }

        System.out.println("\n========== ALL BOOKS ==========");

        for (Book book : bookList) {
            book.displayBook();
            System.out.println("-----------------------------");
        }

        System.out.println("Total Books: " + bookList.size());

        System.out.println("\nBooks With Zero Available Copies:");

        boolean found = false;

        for (Book book : bookList) {
            if (book.getAvailableCopies() == 0) {
                System.out.println(book.getBookName());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Unavailable Books!");
        }
    }

    // 3. Search Book
    public void searchBook(int bookId) {

        if (bookMap.containsKey(bookId)) {
            System.out.println("\nBook Found!");
            bookMap.get(bookId).displayBook();
        } else {
            System.out.println("Book Not Found!");
        }
    }

    // 4. Register Student
    public void registerStudent(String name, String contact,
                                String department, int year) {

        Student student = new Student(
                nextMemberId, name, contact, department, year);

        members.add(student);

        System.out.println("Student Registered Successfully!");
        System.out.println("Generated Member ID: " + nextMemberId);

        nextMemberId++;
    }

    // 5. Register Faculty
    public void registerFaculty(String name, String contact,
                                String department, String designation) {

        Faculty faculty = new Faculty(
                nextMemberId, name, contact, department, designation);

        members.add(faculty);

        System.out.println("Faculty Registered Successfully!");
        System.out.println("Generated Member ID: " + nextMemberId);

        nextMemberId++;
    }

    // 6. Display All Members
    public void displayMembers() {

        if (members.isEmpty()) {
            System.out.println("No Members Registered!");
            return;
        }

        System.out.println("\n========== ALL MEMBERS ==========");

        for (LibraryMember member : members) {
            member.displayMemberDetails();
        }

        System.out.println("Total Members: " + members.size());
    }

    // 7. Search Member
    public LibraryMember searchMember(int memberId) {

        for (LibraryMember member : members) {

            if (member.getMemberId() == memberId) {
                System.out.println("Member Found!");
                member.displayMemberDetails();
                return member;
            }
        }

        System.out.println("Member Not Found!");
        return null;
    }

    // 8. Issue Book
    @Override
    public void issueBook(int bookId, int memberId) {

        LibraryMember member = null;

        for (LibraryMember m : members) {
            if (m.getMemberId() == memberId) {
                member = m;
                break;
            }
        }

        if (member == null) {
            System.out.println("Member Not Found!");
            return;
        }

        if (!bookMap.containsKey(bookId)) {
            System.out.println("Book Not Found!");
            return;
        }

        Book book = bookMap.get(bookId);

        if (book.getAvailableCopies() <= 0) {
            System.out.println("No Available Copies!");
            return;
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);

        IssueRecord record = new IssueRecord(
                nextIssueId, memberId, bookId, book.getBookName());

        issueRecords.put(nextIssueId, record);

        issuedBookIds.add(bookId);

        nextIssueId++;

        System.out.println("\nBook Issued Successfully!");
        System.out.println("Member: " + member.getMemberName());
        System.out.println("Book: " + book.getBookName());
        System.out.println("Available Copies: " + book.getAvailableCopies());
    }

    // 9. Return Book
    @Override
    public void returnBook(int bookId, int memberId) {

        if (!bookMap.containsKey(bookId)) {
            System.out.println("Book Not Found!");
            return;
        }

        IssueRecord activeRecord = null;

        for (IssueRecord record : issueRecords.values()) {

            if (record.getBookId() == bookId
                    && record.getMemberId() == memberId
                    && record.getIssueStatus().equals("Active")) {

                activeRecord = record;
                break;
            }
        }

        if (activeRecord == null) {
            System.out.println("No Active Issue Record Found!");
            return;
        }

        Book book = bookMap.get(bookId);

        book.setAvailableCopies(book.getAvailableCopies() + 1);

        activeRecord.setIssueStatus("Returned");

        // Remove ID only when no other active issue exists
        boolean stillIssued = false;

        for (IssueRecord record : issueRecords.values()) {

            if (record.getBookId() == bookId
                    && record.getIssueStatus().equals("Active")) {

                stillIssued = true;
                break;
            }
        }

        if (!stillIssued) {
            issuedBookIds.remove(bookId);
        }

        System.out.println("\nBook Returned Successfully!");
        System.out.println("Book Name: " + book.getBookName());
        System.out.println("Available Copies: " + book.getAvailableCopies());
    }

    // 10. Display Issued Books
    public void displayIssuedBooks() {

        if (issueRecords.isEmpty()) {
            System.out.println("No Issue Records Available!");
            return;
        }

        System.out.println("\n========== ISSUE RECORDS ==========");

        for (IssueRecord record : issueRecords.values()) {
            record.displayRecord();
        }
    }

    // Display only active issue records
    public void displayActiveIssues() {

        boolean found = false;

        System.out.println("\n========== ACTIVE ISSUES ==========");

        for (IssueRecord record : issueRecords.values()) {

            if (record.getIssueStatus().equals("Active")) {
                record.displayRecord();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Active Issues!");
        }
    }

    // 11. Library Statistics
    public void generateReport() {

        int totalCopies = 0;
        int activeIssues = 0;
        int unavailableBooks = 0;

        for (Book book : bookList) {

            totalCopies += book.getAvailableCopies();

            if (book.getAvailableCopies() == 0) {
                unavailableBooks++;
            }
        }

        for (IssueRecord record : issueRecords.values()) {

            if (record.getIssueStatus().equals("Active")) {
                activeIssues++;
            }
        }

        System.out.println("\n========== LIBRARY REPORT ==========");

        System.out.println("Total Books Registered: " + bookList.size());

        System.out.println("Total Members Registered: " + members.size());

        System.out.println("Total Active Issue Records: " + activeIssues);

        System.out.println("Total Available Book Copies: " + totalCopies);

        System.out.println("Books Currently Unavailable: " + unavailableBooks);

        System.out.println("Unique Issued Book IDs: " + issuedBookIds.size());

        System.out.println("====================================");
    }
}
