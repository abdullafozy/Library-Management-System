package app;

import model.Book;
import model.Magazine;
import model.LibraryItem;

public class Main {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {
        LibraryManager manager = new LibraryManager();
        LibraryItem book = new Book(1, "Java", "James", "12345");
        LibraryItem magazine = new Magazine(2, "Tech Today", 5, "Tech Publisher");

        check("add book", manager.addItem(book));
        check("add magazine", manager.addItem(magazine));
        check("reject duplicate ID", !manager.addItem(new Book(1, "X", "Y", "Z")));
        check("reject null", !manager.addItem(null));
        check("find existing", manager.findItemById(1) == book);
        check("find missing", manager.findItemById(99) == null);

        check("borrow", manager.borrowItem(1));
        check("borrow twice fails", !manager.borrowItem(1));
        check("return", manager.returnItem(1));
        check("return twice fails", !manager.returnItem(1));
        check("borrow missing fails", !manager.borrowItem(99));

        check("book fee", manager.calculateLateFee(1, 3) == 15);
        check("magazine fee", manager.calculateLateFee(2, 3) == 6);
        check("zero days", manager.calculateLateFee(1, 0) == 0);
        check("missing item fee", manager.calculateLateFee(99, 3) == -1);

        checkThrows("negative days", () -> manager.calculateLateFee(1, -1));
        checkThrows("ID zero", () -> new Book(0, "T", "A", "I"));
        checkThrows("empty title", () -> new Book(3, "  ", "A", "I"));
        checkThrows("empty author", () -> new Book(3, "T", "", "I"));
        checkThrows("empty ISBN", () -> new Book(3, "T", "A", ""));
        checkThrows("bad issue number", () -> new Magazine(3, "T", 0, "P"));

        manager.getAllItems().clear();
        check("list copy is protected", manager.getAllItems().size() == 2);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
        } else {
            failed++;
        }
        System.out.println((condition ? "PASS  " : "FAIL  ") + name);
    }

    private static void checkThrows(String name, Runnable action) {
        try {
            action.run();
            check(name, false);
        } catch (IllegalArgumentException ex) {
            check(name, true);
        }
    }
}