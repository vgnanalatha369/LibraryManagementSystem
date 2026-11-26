
public class IssueRecord {

    private int issueId;
    private int memberId;
    private int bookId;
    private String bookName;
    private String issueStatus;

    public IssueRecord(int issueId, int memberId,
                       int bookId, String bookName) {

        this.issueId = issueId;
        this.memberId = memberId;
        this.bookId = bookId;
        this.bookName = bookName;
        this.issueStatus = "Active";
    }

    public int getIssueId() {
        return issueId;
    }

    public int getMemberId() {
        return memberId;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public String getIssueStatus() {
        return issueStatus;
    }

    public void setIssueStatus(String issueStatus) {
        this.issueStatus = issueStatus;
    }

    public void displayRecord() {

        System.out.println("Issue ID: " + issueId);
        System.out.println("Member ID: " + memberId);
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Status: " + issueStatus);

        System.out.println("-----------------------------");
    }
}
