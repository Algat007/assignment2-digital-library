import java.time.Year;
import java.util.Objects;

// Abstraction: common state and behavior for all library items.
public abstract class LibraryItem {
    private final String id;
    private String title;
    private int year;
    private Library library;
    private LibraryUser borrower;

    protected LibraryItem(String id, String title, int year) {
        this.id = requireText(id, "ID");
        setTitle(title);
        setYear(year);
    }

    static String requireText(String value, String field) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " cannot be empty");
        }
        return value.trim();
    }

    public final String getId() { return id; }
    public final String getTitle() { return title; }
    public final void setTitle(String title) { this.title = requireText(title, "Title"); }
    public final int getYear() { return year; }
    public final void setYear(int year) {
        if (year < 1450 || year > Year.now().getValue()) {
            throw new IllegalArgumentException("Invalid publication year: " + year);
        }
        this.year = year;
    }

    public final boolean isAvailable() { return borrower == null; }
    public final LibraryUser getBorrower() { return borrower; }

    final Library getLibrary() { return library; }
    final void registerIn(Library library) {
        if (this.library != null) throw new IllegalStateException("Already registered");
        this.library = Objects.requireNonNull(library);
    }
    final void markBorrowed(LibraryUser user) {
        if (library == null || !isAvailable()) throw new IllegalStateException("Item cannot be borrowed");
        borrower = Objects.requireNonNull(user);
    }
    final void markReturned(LibraryUser user) {
        if (borrower != user) throw new IllegalStateException("Only the borrower can return an item");
        borrower = null;
    }

    public final boolean isOlderThan(LibraryItem other) {
        if (other == null) throw new IllegalArgumentException("Other item cannot be null");
        return year < other.year;
    }

    // Subclasses supply different implementations.
    public abstract String getType();
    public abstract String getCreator();

    @Override
    public String toString() {
        return getType() + "{id='" + id + "', title='" + title
                + "', creator='" + getCreator() + "', year=" + year
                + ", available=" + isAvailable() + "}";
    }

    // The identifier is immutable, so editing a title does not change equality.
    @Override
    public final boolean equals(Object other) {
        if (this == other) return true;
        if (other == null || getClass() != other.getClass()) return false;
        return id.equals(((LibraryItem) other).id);
    }

    @Override
    public final int hashCode() {
        return Objects.hash(getClass(), id);
    }
}
