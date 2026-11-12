package com.productstar.step1.block1.arraylist;

public class Main {
    public static void main(String[] args) {
        // Создаем список для строк (String)
        DefaultCustomArrayList<String> list = new DefaultCustomArrayList<>();

        System.out.println("--- Проверка add и size ---");
        list.add("Мама");
        list.add("Папа");
        list.add("Сын");
        System.out.println("Размер списка: " + list.size()); // Ожидаем 3
        System.out.println("Пустой? " + list.isEmpty());    // Ожидаем false

        System.out.println("\n--- Проверка get ---");
        System.out.println("Элемент с индексом 0: " + list.get(0)); // Мама
        System.out.println("Элемент с индексом 2: " + list.get(2)); // Сын

        System.out.println("\n--- Проверка contains ---");
        System.out.println("Есть ли 'Папа'? " + list.contains("Папа"));   // true
        System.out.println("Есть ли 'Дочь'? " + list.contains("Дочь"));   // false

        System.out.println("\n--- Проверка remove ---");
        // Удаляем "Папа"
        boolean removed = list.remove("Папа");
        System.out.println("Удалось удалить 'Папа'? " + removed); // true
        System.out.println("Новый размер: " + list.size()); // 2
        System.out.println("Элемент 1 теперь: " + list.get(1)); // Сын (сдвинулся)

        System.out.println("\n--- Проверка for-each (iterator) ---");
        for (String s : list) {
            System.out.println(s);
        }

        System.out.println("\n--- Проверка clear ---");
        list.clear();
        System.out.println("После очистки пустой? " + list.isEmpty()); // true
        System.out.println("Размер: " + list.size()); // 0
    }
}
