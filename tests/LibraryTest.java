import java.time.Year;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class LibraryTest {
    private static int passed, failed;

    private static void check(String description, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + description);
        } else {
            failed++;
            System.out.println("FAIL: " + description);
        }
    }

    private static boolean rejects(Runnable action) {
        try { action.run(); return false; }
        catch (IllegalArgumentException e) { return true; }
    }

    private static boolean immutable(Runnable action) {
        try { action.run(); return false; }
        catch (UnsupportedOperationException e) { return true; }
    }

    public static void main(String[] args) {
        Library l = new Library("L1", "Library", "Astana");
        Library other = new Library("L2", "Other", "Astana");
        Book a = new Book("Clean Code", "Robert C. Martin", "978-0132350884", 2008);
        Book b = new Book("1984", "George Orwell", "978-0451524935", 1949);
        Book c = new Book("Head First Java", "Kathy Sierra", "978-0596009205", 2005);
        Magazine m = new Magazine("M1", "Science Today", "Example Press", 2024, 7);
        Book duplicate = new Book("Renamed", "Robert C. Martin", "0132350882", 2008);
        LibraryUser u = new LibraryUser("Aliya", "U1");
        LibraryUser v = new LibraryUser("Dias", "U2");

        check("Empty pool", l.getItems().isEmpty());
        check("Empty oldest", l.getOldestItem() == null);
        check("Empty search", l.searchByTitle("x").isEmpty());
        check("Null item rejected", !l.addItem(null));
        check("Add mixed items", l.addItem(a) && l.addItem(b) && l.addItem(c) && l.addItem(m));
        check("Pool size", l.getItemCount() == 4);
        check("Same instance rejected", !l.addItem(a));
        check("Duplicate normalized ISBN rejected", !l.addItem(duplicate));
        check("Same item in another library rejected", !other.addItem(a));
        check("Availability count unaffected by duplicate", l.countAvailable() == 4);
        check("Defensive view of pool", immutable(() -> l.getItems().clear()));
        check("Partial case-insensitive title", l.searchByTitle(" CODE ").equals(List.of(a)));
        check("Trimmed exact title", l.findByTitle(" 1984 ") == b);
        check("Unknown title", l.findByTitle("missing") == null);
        check("Blank or null query", l.searchByTitle(" ").isEmpty() && l.searchByTitle(null).isEmpty());
        check("Creator search", l.searchByCreator("orwell").equals(List.of(b)));
        check("Magazine publisher search", l.searchByCreator("example").equals(List.of(m)));
        check("ISBN-13 lookup", l.findByIsbn("978-0132350884") == a);
        check("ISBN-10 lookup", l.findByIsbn("0132350882") == a);
        check("Invalid ISBN lookup", l.findByIsbn("abc") == null && l.findByIsbn(null) == null);
        check("Filter year inclusive", l.filterByYear(1949, 2005).equals(List.of(b, c)));
        check("Invalid year range rejected", rejects(() -> l.filterByYear(2000, 1900)));
        check("Filter by type", l.filterByType(" magazine ").equals(List.of(m)));
        check("Filter by author", l.filterByAuthor(" george orwell ").equals(List.of(b)));
        check("Sort titles", l.sortByTitle().equals(List.of(b, a, c, m)));
        check("Sort years", l.sortByYear().equals(List.of(b, c, a, m)));
        check("Sort creators", l.sortByCreator().equals(List.of(m, b, c, a)));
        check("Sorting does not mutate pool", l.getItems().equals(List.of(a, b, c, m)));
        check("Oldest", l.getOldestItem() == b);
        check("Compare different years", b.isOlderThan(a) && !a.isOlderThan(b));
        check("Compare equal years", !a.isOlderThan(duplicate));
        check("Null comparison rejected explicitly", rejects(() -> a.isOlderThan(null)));
        check("Polymorphic type", a.getType().equals("Book") && m.getType().equals("Magazine"));
        check("Polymorphic creator", m.getCreator().equals("Example Press"));
        check("Magazine toString", m.toString().contains("issue=7"));

        check("Initial availability", l.countAvailable() == 4);
        check("Unregistered item denied", !u.borrowBook(duplicate));
        check("Null borrow denied", !u.borrowItem(null));
        check("Borrow book", u.borrowBook(a) && !a.isAvailable() && a.getBorrower() == u);
        check("Double borrow denied", !v.borrowItem(a) && !u.borrowItem(a));
        check("Available filter after borrow", l.filterAvailable().equals(List.of(b,c,m)));
        check("Borrow magazine", u.borrowItem(m));
        check("Borrow third item", u.borrowBook(b) && u.getBorrowedCount() == 3);
        check("Fourth item denied", !u.borrowBook(c) && c.isAvailable());
        check("Borrowed list protected", immutable(() -> u.getBorrowedItems().clear()));
        check("Wrong user cannot return", !v.returnItem(a));
        check("Equal but different object cannot be returned", !u.returnBook(duplicate));
        check("Null return denied", !u.returnItem(null));
        check("Return middle item", u.returnItem(m) && m.isAvailable() && u.getBorrowedCount() == 2);
        check("Returned item borrowable again", v.borrowItem(m) && m.getBorrower() == v);
        check("Repeated return denied", !u.returnItem(m));
        check("Return remaining items", u.returnBook(a) && u.returnBook(b) && u.getBorrowedCount() == 0);
        check("Return magazine", v.returnItem(m) && l.countAvailable() == 4);

        check("Equals reflexive", a.equals(a));
        check("Equals symmetric", a.equals(duplicate) && duplicate.equals(a));
        Book third = new Book("Another title", "Another author", "9780132350884", 2008);
        check("Equals transitive", a.equals(duplicate) && duplicate.equals(third) && a.equals(third));
        check("Equal objects same hash", a.hashCode() == duplicate.hashCode());
        check("Different ISBN unequal", !a.equals(b));
        check("Different subclass unequal", !a.equals(new Magazine(a.getId(), "Same ID", "Press", 2008, 1)));
        check("Null and other types unequal", !a.equals(null) && !a.equals("text"));
        Set<LibraryItem> set = new HashSet<>(List.of(a, duplicate, third, b, m));
        check("HashSet deduplication", set.size() == 3);
        int hash = a.hashCode();
        a.setTitle("Clean Code Updated");
        check("Mutable title does not change identity", hash == a.hashCode() && a.equals(duplicate) && set.contains(a));
        check("User equality and hash", u.equals(new LibraryUser("Other name", "U1")) && u.hashCode() == new LibraryUser("Aliya", "U1").hashCode());
        check("Library equality and hash", l.equals(new Library("L1", "Other name", "City")) && l.hashCode() == new Library("L1", "Other", "City").hashCode());
        check("Blank title rejected", rejects(() -> a.setTitle(" ")));
        check("Null author rejected", rejects(() -> a.setAuthor(null)));
        check("Bad ISBN syntax rejected", rejects(() -> new Book("T","A","abc",2000)));
        check("Bad ISBN check digit rejected", rejects(() -> new Book("T","A","9780132350885",2000)));
        check("Future year rejected", rejects(() -> a.setYear(Year.now().getValue()+1)));
        check("Current year accepted", new Magazine("M2","T","P",Year.now().getValue(),1).getYear()==Year.now().getValue());
        check("Invalid issue rejected", rejects(() -> m.setIssueNumber(0)));
        check("Blank user ID rejected", rejects(() -> new LibraryUser("A"," ")));
        check("Blank address rejected", rejects(() -> l.setAddress(" ")));
        check("Trim title and author", new Book(" T ", " A ", "9780132350884",2000).getTitle().equals("T"));
        check("Updated title searchable", l.searchByTitle("updated").equals(List.of(a)));

        System.out.println("\nRESULT: " + passed + " passed, " + failed + " failed.");
        if (failed > 0) throw new AssertionError("Some tests failed");
    }
}
