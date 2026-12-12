package model;

public class Magazine extends LibraryItem {

    private int issueNumber;
    private String publisher;

    public Magazine(int id, String title, int issueNumber, String publisher) {
        super(id, title);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public String getPublisher() {
        return publisher;
    }

    @Override
    public String getDetails() {
        return getId() + " " + getTitle() + " " + issueNumber + " " + publisher;
    }
}
