# Assignment 2 — Подготовка к защите

## Короткая речь на английском

My project is a Digital Library System. It is a continuation of Assignment 1.
I created an abstract class called LibraryItem. Book and Magazine extend this class.
The Library class stores these objects in an ArrayList. It can search, filter, and sort them.
I use private fields, getters and setters to implement encapsulation.
Polymorphism allows the library to work with different item types using the same methods.
I also override toString, equals and hashCode. The program demonstrates borrowing and returning items, and prevents duplicate items.

## Вопросы и ответы

1. **What is abstraction?** — Abstraction shows important features and hides implementation details. LibraryItem defines the common properties of books and magazines.
   - Абстракция выделяет общее поведение. Нельзя создать объект LibraryItem напрямую.
2. **What is encapsulation?** — Encapsulation protects data with private fields and controlled public methods.
   - Например, year нельзя изменить некорректно через setYear. Доступность меняется при выдаче и возврате.
3. **What is inheritance?** — Inheritance allows a child class to reuse fields and methods from a parent class.
   - Book и Magazine наследуются от LibraryItem через extends.
4. **What is polymorphism?** — A parent class reference can refer to objects of different subclasses.
   - В одном списке List<LibraryItem> находятся книги и журналы. При вызове getType() результат зависит от реального класса.
5. **Why ArrayList?** — It is a dynamic collection that can grow when new items are added.
   - В Assignment 1 были массивы фиксированного размера, теперь коллекция расширяется.
6. **What is filtering?** — Selecting items that meet a condition.
   - filterByYear выбирает элементы в заданном диапазоне, filterAvailable — доступные.
7. **What is searching?** — Finding items by a query.
   - searchByTitle ищет по части названия без учёта регистра и лишних пробелов.
8. **What is sorting?** — Arranging elements in a specific order.
   - sortByYear использует Comparator; результат отсортирован, исходная коллекция не меняется.
9. **What is toString()?** — It returns a readable description of an object.
10. **What is equals()?** — It compares the logical identity of objects, rather than their memory references.
    - Для книги идентичность определяется нормализованным ISBN; для журнала — идентификатором.
11. **What is hashCode()?** — It returns a hash value used by collections such as HashSet.
    - Если два объекта равны по equals, у них одинаковый hashCode. Обратное не всегда верно.
12. **Why are IDs final?** — They must not change after object creation, so equality and hash codes stay stable.
13. **What happens if a book is already borrowed?** — The borrow method returns false and the book remains with its borrower.

## Как показать проект преподавателю

1. Запусти Main.
2. Покажи, что в общей коллекции находятся 5 книг и 1 журнал.
3. Покажи поиск по названию, автору и ISBN.
4. Покажи фильтрацию и сортировку.
5. Покажи успешную выдачу и отказ при повторной попытке взять занятую книгу.
6. Покажи equals и hashCode: у двух разных объектов с одинаковым ISBN equals возвращает true, а HashSet хранит один элемент.
7. Покажи структуру классов и объясни extends, abstract, private, final, @Override.
8. При необходимости запусти LibraryTest: 75 проверок.
