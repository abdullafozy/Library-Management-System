package model;

public class Book extends LibraryItem {

    private static final int FEE_PER_DAY = 5;

    private String author;
    private String isbn;

    public Book(int id, String title, String author, String isbn) {
        super(id, title);    //super بتستدعي Constructor الأب LibraryItem
        setAuthor(author);   //method call
        setIsbn(isbn);       //method call
    }

    public String getAuthor() {
        return author;
    }
            //Method Declaration
    public void setAuthor(String author) {
        this.author = requireText(author, "Author");
    } 

    public String getIsbn() {
        return isbn;
    }
            //Method Declaration
    public void setIsbn(String isbn) {
        this.isbn = requireText(isbn, "ISBN");
    }

    @Override   //معناها إننا بنعمل Override لـ Method موجودة أصلًا في LibraryItem
    public String getDetails() {
        return "Book #" + getId() + ": " + getTitle() + " by " + author + " (ISBN " + isbn + ")";
    }

    @Override
    public int calculateLateFee(int daysLate) {
        return requireValidDays(daysLate) * FEE_PER_DAY;
    }
}