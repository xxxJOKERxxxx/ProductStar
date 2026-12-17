package com.productstar.step1.block3.hashmap;

import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class Library {

    // HashMap: ключ — название книги, значение — количество на складе.
    // Порядок книг не важен, важна быстрая проверка и изменение остатка по ключу.
    private Map<String, Integer> books;

    // LinkedHashMap: сохраняет порядок добавления записей (очередность выдачи книг).
    // Ключ — книга, значение — читатель.
    private Map<String, String> borrowHistory;

    // HashSet: хранит только уникальные категории, дубликаты игнорируются.
    private Set<String> categories;

    // LinkedHashSet: уникальные авторы + сохранение порядка их добавления.
    private Set<String> authors;

    public Library() {
        books = new HashMap<>();
        borrowHistory = new LinkedHashMap<>();
        categories = new HashSet<>();
        authors = new LinkedHashSet<>();
    }

    // getOrDefault берет текущее количество книги или 0, если книги еще нет,
    // затем прибавляет count и кладет обратно в Map.
    public void addBook(String title, int count) {
        books.put(title, books.getOrDefault(title, 0) + count);
    }

    public boolean borrowBook(String title, String reader) {
        // Сначала проверяем, что книга вообще есть в каталоге и остаток > 0
        if (books.containsKey(title) && books.get(title) > 0) {
            // Уменьшаем остаток на 1
            books.put(title, books.get(title) - 1);
            // Записываем выдачу в LinkedHashMap (порядок вызовов сохраняется)
            borrowHistory.put(title, reader);
            return true;
        }
        return false;
    }

    // add() в HashSet сам отсеивает дубликаты категорий
    public void addCategory(String category) {
        categories.add(category);
    }

    // contains() проверяет наличие категории за счет хэширования
    public boolean containsCategory(String category) {
        return categories.contains(category);
    }

    // add() в LinkedHashSet сохраняет уникальность и порядок добавления
    public void addAuthor(String author) {
        authors.add(author);
    }

    public void showAvailableBooks() {
        System.out.println("=== Доступные книги ===");
        // entrySet() возвращает набор пар ключ-значение для обхода HashMap
        for (Map.Entry<String, Integer> entry : books.entrySet()) {
            System.out.printf("'%s' - %d шт.%n",
                    entry.getKey(), entry.getValue());
        }
    }

    public void showBorrowHistory() {
        System.out.println("=== История выдачи ===");
        // LinkedHashMap отдает записи ровно в том порядке, в котором их добавляли
        for (Map.Entry<String, String> entry : borrowHistory.entrySet()) {
            System.out.printf("Книга '%s' выдана читателю: %s%n",
                    entry.getKey(), entry.getValue());
        }
    }

    public void showAuthors() {
        System.out.println("=== Авторы ===");
        for (String author : authors) {
            System.out.println(author);
        }
    }

    public static void main(String[] args) {
        Library library = new Library();

        library.addBook("Война и мир", 3);
        library.addBook("Евгений Онегин", 2);

        library.addCategory("Роман");
        library.addCategory("Поэзия");
        library.addCategory("Роман"); // дубликат не добавится (HashSet)

        library.addAuthor("Л.Н. Толстой");
        library.addAuthor("А.С. Пушкин");
        library.addAuthor("Л.Н. Толстой"); // дубликат не добавится (LinkedHashSet)

        library.borrowBook("Война и мир", "Иван Петров");
        library.borrowBook("Евгений Онегин", "Мария Иванова");

        library.showAvailableBooks();
        library.showBorrowHistory();

        library.showAuthors();

        System.out.println("Категория 'Роман' есть? " + library.containsCategory("Роман"));
        System.out.println("Категория 'Фантастика' есть? " + library.containsCategory("Фантастика"));
    }
}