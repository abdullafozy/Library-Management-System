package model;

public abstract class LibraryItem {

    private int id;
    private String title;
    private boolean isBorrowed;

    public LibraryItem(int id, String title) {
        this.id = id;
        this.title = title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public boolean borrow() {
        if (isBorrowed) {
            return false;
        } else {
            isBorrowed = true;
            return true;
        }
    }

    public boolean returnItem() {
        if (!isBorrowed) {
            return false;
        } else {
            isBorrowed = false;
            return true;
        }
    }

    public abstract String getDetails();

    public int calculateLateFee(int daysLate) {
        if (daysLate < 0) {
            System.out.println("enter right number");
            return 0;
        }
        int delay = daysLate * 5;
        return delay;
    }
}
