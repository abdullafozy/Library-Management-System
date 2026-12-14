package model;

public class Magazine extends LibraryItem {

    private static final int FEE_PER_DAY = 2;

    private int issueNumber;
    private String publisher;

    public Magazine(int id, String title, int issueNumber, String publisher) {
        super(id, title);
        setIssueNumber(issueNumber);   //رقم الاصدار
        setPublisher(publisher);
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(int issueNumber) {
        if (issueNumber <= 0) {
            throw new IllegalArgumentException("Issue number must be positive.");
        }
        this.issueNumber = issueNumber;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = requireText(publisher, "Publisher");
    }

    @Override
    public String getDetails() {
        return "Magazine #" + getId() + ": " + getTitle() + ", issue " + issueNumber + " (" + publisher + ")";
    }

    @Override
    public int calculateLateFee(int daysLate) {
        return requireValidDays(daysLate) * FEE_PER_DAY;
    }
}