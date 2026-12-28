import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class LibraryUser {
    private static final int MAX_ITEMS = 3;
    private final String userId;
    private String name;
    private final List<LibraryItem> borrowedItems = new ArrayList<>();

    public LibraryUser(String name, String userId) {
        this.userId = LibraryItem.requireText(userId, "User ID");
        setName(name);
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public final void setName(String name) { this.name = LibraryItem.requireText(name, "Name"); }
    public int getBorrowedCount() { return borrowedItems.size(); }

    public List<LibraryItem> getBorrowedItems() {
        return Collections.unmodifiableList(new ArrayList<>(borrowedItems));
    }

    public boolean borrowItem(LibraryItem item) {
        if (item == null || item.getLibrary() == null || !item.isAvailable()
                || borrowedItems.size() >= MAX_ITEMS) {
            return false;
        }
        item.markBorrowed(this);
        borrowedItems.add(item);
        return true;
    }

    public boolean returnItem(LibraryItem item) {
        if (item == null || item.getBorrower() != this) return false;
        // Return the exact borrowed instance, not a different object with the same ID.
        for (int i = 0; i < borrowedItems.size(); i++) {
            if (borrowedItems.get(i) == item) {
                item.markReturned(this);
                borrowedItems.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean borrowBook(Book book) { return borrowItem(book); }
    public boolean returnBook(Book book) { return returnItem(book); }

    @Override
    public String toString() {
        return "LibraryUser{id='" + userId + "', name='" + name
                + "', borrowed=" + borrowedItems.size() + "/" + MAX_ITEMS
                + ", items=" + borrowedItems + "}";
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (other == null || getClass() != other.getClass()) return false;
        return userId.equals(((LibraryUser) other).userId);
    }

    @Override
    public int hashCode() { return Objects.hash(getClass(), userId); }
}
