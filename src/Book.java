import java.util.Locale;

public class Book extends LibraryItem {
    private String author;

    public Book(String title, String author, String isbn, int year) {
        super(normalizeIsbn(isbn), title, year);
        setAuthor(author);
    }

    static String normalizeIsbn(String isbn) {
        String value = requireText(isbn, "ISBN").replaceAll("[\\s-]", "").toUpperCase(Locale.ROOT);
        // Validate ISBN-10/ISBN-13 syntax and check digit; identifier is immutable.
        if (!value.matches("(?:[0-9]{9}[0-9X]|[0-9]{13})")) {
            throw new IllegalArgumentException("Invalid ISBN format: " + isbn);
        }
        int sum = 0;
        if (value.length() == 13) {
            for (int i = 0; i < 13; i++) {
                sum += (value.charAt(i) - '0') * (i % 2 == 0 ? 1 : 3);
            }
            if (sum % 10 != 0) throw new IllegalArgumentException("Invalid ISBN check digit");
        } else {
            for (int i = 0; i < 10; i++) {
                int digit = value.charAt(i) == 'X' ? 10 : value.charAt(i) - '0';
                sum += digit * (10 - i);
            }
            if (sum % 11 != 0) throw new IllegalArgumentException("Invalid ISBN check digit");
            // Convert ISBN-10 to the equivalent ISBN-13 for consistent equality.
            String prefix = "978" + value.substring(0, 9);
            int total = 0;
            for (int i = 0; i < 12; i++) {
                total += (prefix.charAt(i) - '0') * (i % 2 == 0 ? 1 : 3);
            }
            value = prefix + ((10 - total % 10) % 10);
        }
        return value;
    }

    public String getIsbn() { return getId(); }
    public String getAuthor() { return author; }
    public final void setAuthor(String author) { this.author = requireText(author, "Author"); }

    @Override
    public String getType() { return "Book"; }
    @Override
    public String getCreator() { return author; }
}
