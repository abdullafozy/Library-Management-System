package app;

import java.util.ArrayList;
import model.LibraryItem;

public class LibraryManager {

    public LibraryManager() {
        items = new ArrayList<>();
    }

    private ArrayList<LibraryItem> items;

    public LibraryItem findItemById(int id) {

        for (LibraryItem item : items) {

            if (item.getId() == id) {
                return item;
            }

        }
        return null;

    }

    public boolean addItem(LibraryItem item) {
        if (item == null) {
            return false;
        }
        if (findItemById(item.getId()) != null) {
            return false;
        } else {
            items.add(item);
            return true;
        }

    }

    public boolean borrowItem(int id) {

        LibraryItem item = findItemById(id);

        if (item == null) {
            return false;
        }

        return item.borrow();
    }

    public boolean returnItem(int id) {

        LibraryItem item = findItemById(id);

        if (item == null) {
            return false;
        }

        return item.returnItem();
    }

    public int calculateLateFee(int id, int daysLate) {
        LibraryItem item = findItemById(id);
        if (item != null) {
            return item.calculateLateFee(daysLate);
        } else {
            return -1;
        }

    }

    public ArrayList<LibraryItem> getAllItems() {
        return new ArrayList<>(items);

    }

}
