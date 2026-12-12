package model;

public class Book extends LibraryItem {

    private final String author;
    private final String ISBN;

    public Book(int id, String title, String author, String ISBN) {
        super(id, title);
        this.author = author;
        this.ISBN = ISBN;

    }

    public String getAuthor() {
        return author;
    }

    public String getISBN() {
        return ISBN;
    }

    @Override
    public String getDetails() {
        return getId() + " " + getTitle() + " " + getAuthor() + " " + getISBN();
    }

}
