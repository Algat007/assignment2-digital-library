// Inheritance: Magazine shares LibraryItem behavior with Book.
public class Magazine extends LibraryItem {
    private String publisher;
    private int issueNumber;

    public Magazine(String id, String title, String publisher, int year, int issueNumber) {
        super(id, title, year);
        setPublisher(publisher);
        setIssueNumber(issueNumber);
    }

    public String getPublisher() { return publisher; }
    public final void setPublisher(String publisher) {
        this.publisher = requireText(publisher, "Publisher");
    }
    public int getIssueNumber() { return issueNumber; }
    public final void setIssueNumber(int issueNumber) {
        if (issueNumber <= 0) throw new IllegalArgumentException("Issue number must be positive");
        this.issueNumber = issueNumber;
    }

    @Override
    public String getType() { return "Magazine"; }
    @Override
    public String getCreator() { return publisher; }
    @Override
    public String toString() { return super.toString() + " [issue=" + issueNumber + "]"; }
}
