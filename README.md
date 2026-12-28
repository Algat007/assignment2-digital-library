# Assignment 2 — Digital Library System

Subject area 11. This Java console project continues Assignment 1 and demonstrates object-oriented programming and collection operations.

## Requirements

JDK 21 (or a newer compatible JDK), IntelliJ IDEA or a terminal. No external libraries, database, or build tool are required.

## Run

From the project root (Windows Command Prompt, PowerShell, macOS or Linux):

```bash
mkdir out
javac -d out src/*.java
java -cp out Main
```

In IntelliJ IDEA, open the project folder, select JDK 21, mark `src` as Sources Root if needed, and run `Main.main()`.

## Classes

| Class | Responsibility |
| --- | --- |
| `LibraryItem` | Abstract base class for shared item fields, validation, availability and object identity. |
| `Book` | Book with author and immutable ISBN. ISBN-10 and ISBN-13 are normalized to ISBN-13 and check digits are validated. |
| `Magazine` | Another kind of library item with publisher and issue number. |
| `LibraryUser` | User who can borrow up to three registered items and return their own items. |
| `Library` | Manages an ArrayList of library items, searching, filtering and sorting. |
| `Main` | Demonstrates the assignment requirements using sample objects. |

## Assignment 2 requirements

| Requirement | Implementation |
| --- | --- |
| Continue the same subject area | Digital Library System, including the original Book, LibraryUser, and Library concepts. |
| Data abstraction | Abstract `LibraryItem` with `getType()` and `getCreator()` abstract methods. |
| Data pool | Private `List<LibraryItem>` backed by an `ArrayList` in `Library`. |
| Filtering | By availability, publication year range, item type and author. |
| Searching | Case-insensitive title and creator search; ISBN lookup. |
| Sorting | By title, year, and creator using comparators; original order is preserved. |
| Encapsulation | Private fields, validating setters, immutable identifiers, and defensive collection views. |
| Inheritance | Book and Magazine extend LibraryItem. |
| Polymorphism | Both subclasses are stored in one list and their overridden methods are called through LibraryItem references. |
| `toString()`, `equals()`, `hashCode()` | Overridden in LibraryItem, LibraryUser, Library; Book and Magazine inherit identity behavior, and Magazine additionally overrides toString. |

## Tests

Compile the project and the standalone test runner (no JUnit required):

```bash
javac -d out src/*.java tests/*.java
java -cp out LibraryTest
```

Verified on OpenJDK 21 with all compiler warnings enabled: **75 checks passed, 0 failed**. Main also completed successfully.

## Design decisions

- A registered item cannot be added twice or registered in another library. Each ISBN represents one catalog item in this simple model.
- The borrower reference determines availability. There is no public setter for availability; the borrowing and returning operations update it automatically.
- Equality and hash codes use immutable identifiers rather than mutable names or titles.
- The project is a single-process, in-memory demonstration, not a persistent or multi-user production library system. The sample book metadata and magazine are illustrative; ISBN validation confirms format and check digit, not catalog authenticity.
