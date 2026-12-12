package app;

import model.Book;
import model.Magazine;
import model.LibraryItem;

public class Main {

    public static void main(String[] args) {

        LibraryManager manager = new LibraryManager();

        Book item1 = new Book(1, "Java", "James", "12345");

        Magazine item2 = new Magazine(2, "Tech Today", 5, "Tech Publisher");

        manager.addItem(item1);
        manager.addItem(item2);
        LibraryItem result = manager.findItemById(1);

        //if (result != null) {
           // System.out.println(result.getDetails());
         //else {
           // System.out.println("Item not found");
        
        System.out.println(manager.borrowItem(1));
System.out.println(manager.borrowItem(1));
System.out.println(manager.returnItem(1));
System.out.println(manager.returnItem(1));
System.out.println(manager.calculateLateFee(1, 3));
System.out.println(manager.calculateLateFee(99, 3));
    }
}
