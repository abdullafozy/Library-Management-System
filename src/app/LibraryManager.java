package app;

import java.util.ArrayList; //نخزن مجموعة من عناصر المكتبة
import model.LibraryItem;

public class LibraryManager {

    private final ArrayList<LibraryItem> items = new ArrayList<>();     //تخزين عناصر المكتبة

    public LibraryItem findItemById(int id) {
        for (LibraryItem item : items) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }

    public boolean addItem(LibraryItem item) {
        if (item == null || findItemById(item.getId()) != null) {
            return false;
        }
        items.add(item);
        return true;
    }

    public boolean borrowItem(int id) {
        LibraryItem item = findItemById(id);
        return item != null && item.borrow();
    }

    public boolean returnItem(int id) {
        LibraryItem item = findItemById(id);
        return item != null && item.returnItem();
    }

    public int calculateLateFee(int id, int daysLate) {
        LibraryItem item = findItemById(id);
        return item == null ? -1 : item.calculateLateFee(daysLate);
    }

    public ArrayList<LibraryItem> getAllItems() {
        return new ArrayList<>(items);
    }
}