import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.function.Predicate;

public class Library {
    private final String libraryId;
    private String name;
    private String address;

    // Data pool: books and magazines are managed using their common base type.
    private final List<LibraryItem> items = new ArrayList<>();

    public Library(String libraryId, String name, String address) {
        this.libraryId = LibraryItem.requireText(libraryId, "Library ID");
        setName(name);
        setAddress(address);
    }

    public String getLibraryId() { return libraryId; }
    public String getName() { return name; }
    public final void setName(String name) { this.name = LibraryItem.requireText(name, "Name"); }
    public String getAddress() { return address; }
    public final void setAddress(String address) { this.address = LibraryItem.requireText(address, "Address"); }
    public int getItemCount() { return items.size(); }
    public List<LibraryItem> getItems() { return Collections.unmodifiableList(new ArrayList<>(items)); }

    public boolean addItem(LibraryItem item) {
        if (item == null || item.getLibrary() != null || items.contains(item)) return false;
        item.registerIn(this);
        items.add(item);
        return true;
    }
    public boolean addBook(Book book) { return addItem(book); }

    private List<LibraryItem> select(Predicate<LibraryItem> condition) {
        List<LibraryItem> result = new ArrayList<>();
        for (LibraryItem item : items) {
            if (condition.test(item)) result.add(item);
        }
        return result;
    }

    private static String normalized(String text) {
        return text == null ? "" : text.trim().toLowerCase(Locale.ROOT);
    }

    public List<LibraryItem> searchByTitle(String query) {
        String value = normalized(query);
        return select(item -> !value.isEmpty() && normalized(item.getTitle()).contains(value));
    }

    public List<LibraryItem> searchByCreator(String query) {
        String value = normalized(query);
        return select(item -> !value.isEmpty() && normalized(item.getCreator()).contains(value));
    }

    public Book findByIsbn(String isbn) {
        String value;
        try {
            value = Book.normalizeIsbn(isbn);
        } catch (IllegalArgumentException e) {
            return null;
        }
        for (LibraryItem item : items) {
            if (item instanceof Book && item.getId().equals(value)) return (Book) item;
        }
        return null;
    }

    public Book findByTitle(String title) {
        String value = normalized(title);
        for (LibraryItem item : items) {
            if (item instanceof Book && normalized(item.getTitle()).equals(value)) return (Book) item;
        }
        return null;
    }

    public List<LibraryItem> filterAvailable() { return select(LibraryItem::isAvailable); }
    public List<LibraryItem> filterByYear(int from, int to) {
        if (from > to) throw new IllegalArgumentException("Invalid year range");
        return select(item -> item.getYear() >= from && item.getYear() <= to);
    }
    public List<LibraryItem> filterByType(String type) {
        String value = normalized(type);
        return select(item -> normalized(item.getType()).equals(value));
    }
    public List<LibraryItem> filterByAuthor(String author) {
        String value = normalized(author);
        return select(item -> item instanceof Book && !value.isEmpty()
                && normalized(item.getCreator()).equals(value));
    }

    private List<LibraryItem> sorted(Comparator<LibraryItem> comparator) {
        List<LibraryItem> result = new ArrayList<>(items);
        result.sort(comparator.thenComparing(LibraryItem::getId));
        return result;
    }

    public List<LibraryItem> sortByTitle() {
        return sorted(Comparator.comparing(LibraryItem::getTitle, String.CASE_INSENSITIVE_ORDER));
    }
    public List<LibraryItem> sortByYear() {
        return sorted(Comparator.comparingInt(LibraryItem::getYear));
    }
    public List<LibraryItem> sortByCreator() {
        return sorted(Comparator.comparing(LibraryItem::getCreator, String.CASE_INSENSITIVE_ORDER));
    }

    public int countAvailable() { return filterAvailable().size(); }
    public LibraryItem getOldestItem() {
        List<LibraryItem> ordered = sortByYear();
        return ordered.isEmpty() ? null : ordered.get(0);
    }

    @Override
    public String toString() {
        return "Library{id='" + libraryId + "', name='" + name + "', address='" + address
                + "', items=" + items.size() + ", available=" + countAvailable() + "}";
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (other == null || getClass() != other.getClass()) return false;
        return libraryId.equals(((Library) other).libraryId);
    }
    @Override
    public int hashCode() { return Objects.hash(getClass(), libraryId); }
}
