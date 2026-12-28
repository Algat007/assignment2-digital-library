import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Library library = new Library("AITU-01", "AITU Library", "Astana");
        Book abai = new Book("Abai Zholy", "Mukhtar Auezov", "978-601-7023-01-0", 1942);
        Book clean = new Book("Clean Code", "Robert C. Martin", "978-0132350884", 2008);
        Book novel = new Book("1984", "George Orwell", "978-0451524935", 1949);
        Book java = new Book("Head First Java", "Kathy Sierra", "978-0596009205", 2005);
        Book prince = new Book("The Little Prince", "Antoine de Saint-Exupery", "978-0156012195", 1943);
        Magazine magazine = new Magazine("MAG-001", "Science Today", "Example Press", 2024, 7);

        library.addItem(abai);
        library.addItem(clean);
        library.addItem(novel);
        library.addItem(java);
        library.addItem(prince);
        library.addItem(magazine);

        System.out.println(library);
        // Polymorphism: the same LibraryItem methods call different subclass implementations.
        System.out.println("\n--- Data pool and polymorphism ---");
        for (LibraryItem item : library.getItems()) {
            System.out.println(item.getType() + ": " + item.getCreator() + " | " + item);
        }

        print("Search title: code", library.searchByTitle(" code "));
        print("Search creator: Orwell", library.searchByCreator("orwell"));
        System.out.println("\nISBN search: " + library.findByIsbn("978-0132350884"));
        print("Filter years 1940-1950", library.filterByYear(1940, 1950));
        print("Filter books", library.filterByType("Book"));
        print("Filter author: George Orwell", library.filterByAuthor("George Orwell"));
        print("Sort by title", library.sortByTitle());
        print("Sort by year", library.sortByYear());
        print("Sort by creator", library.sortByCreator());

        LibraryUser aliya = new LibraryUser("Aliya Nurlanovna", "U001");
        LibraryUser dias = new LibraryUser("Dias Serikov", "U002");
        System.out.println("\n--- Borrowing and returning ---");
        System.out.println("Aliya borrows Clean Code: " + aliya.borrowBook(clean));
        System.out.println("Aliya borrows magazine: " + aliya.borrowItem(magazine));
        System.out.println("Dias tries the borrowed book: " + dias.borrowBook(clean));
        System.out.println("Dias borrows 1984: " + dias.borrowBook(novel));
        System.out.println(aliya);
        System.out.println(dias);
        print("Available items", library.filterAvailable());
        System.out.println("Aliya returns Clean Code: " + aliya.returnBook(clean));
        System.out.println("Dias tries to return the magazine: " + dias.returnItem(magazine));
        System.out.println("Available now: " + library.countAvailable());

        System.out.println("\n--- Comparing objects ---");
        Book sameBook = new Book("Clean Code (copy)", "Robert C. Martin", "9780132350884", 2008);
        System.out.println("Same reference: " + (clean == sameBook));
        System.out.println("Same ISBN (equals): " + clean.equals(sameBook));
        System.out.println("Same hash code: " + (clean.hashCode() == sameBook.hashCode()));
        Set<LibraryItem> unique = new HashSet<>();
        unique.add(clean);
        unique.add(sameBook);
        System.out.println("Unique items in HashSet: " + unique.size());
        System.out.println("Duplicate accepted by library: " + library.addItem(sameBook));
        System.out.println("Oldest item: " + library.getOldestItem());
        System.out.println("Abai Zholy older than 1984: " + abai.isOlderThan(novel));
        System.out.println("Same borrowed count: " + (aliya.getBorrowedCount() == dias.getBorrowedCount()));
        System.out.println("Same user ID: " + aliya.equals(new LibraryUser("Aliya", "U001")));

        System.out.println("\n--- Encapsulation and validation ---");
        novel.setTitle("Nineteen Eighty-Four");
        System.out.println("Updated title: " + novel.getTitle());
        try {
            novel.setYear(3000);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected invalid year: " + e.getMessage());
        }
    }

    private static void print(String label, List<LibraryItem> items) {
        System.out.println("\n--- " + label + " (" + items.size() + ") ---");
        for (LibraryItem item : items) System.out.println(item);
    }
}
