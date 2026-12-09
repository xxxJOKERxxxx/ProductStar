package com.productstar.step1.block3.practice01;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Task3_InventoryManager {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Используем LinkedHashMap, так как он сохраняет ПОРЯДОК ДОБАВЛЕНИЯ элементов.
        // Обычный HashMap порядок не гарантирует. <String, Integer> = <Название, Количество>.
        Map<String, Integer> inventory = new LinkedHashMap<>();

        System.out.println("Добро пожаловать в Инвентарь приключенца!");

        while (true) {
            System.out.println("\nВыберите действие:");
            System.out.println("1 - Добавить новый предмет");
            System.out.println("2 - Изменить количество предметов");
            System.out.println("3 - Удалить предмет");
            System.out.println("4 - Найти предмет по названию");
            System.out.println("5 - Показать весь инвентарь");
            System.out.println("6 - Выход");
            System.out.print("Ваш выбор: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Введите название предмета: ");
                    String itemName = scanner.nextLine();
                    if (itemName.trim().isEmpty()) {
                        System.out.println("Ошибка: название не может быть пустым.");
                        break;
                    }

                    System.out.print("Введите количество: ");
                    int quantity = scanner.nextInt();
                    scanner.nextLine();

                    if (quantity <= 0) {
                        System.out.println("Ошибка: количество должно быть больше нуля.");
                        break;
                    }

                    // getOrDefault возвращает текущее значение, если ключ есть,
                    // или 0, если ключа нет. Это защищает от NullPointerException.
                    int currentQty = inventory.getOrDefault(itemName, 0);
                    inventory.put(itemName, currentQty + quantity);
                    System.out.println("Предмет \"" + itemName + "\" успешно добавлен/обновлен.");
                    break;
                case 2:
                    System.out.print("Введите название предмета: ");
                    String updateName = scanner.nextLine();

                    if (!inventory.containsKey(updateName)) {
                        System.out.println("Предмет не найден.");
                        break;
                    }

                    System.out.print("Введите новое количество: ");
                    int newQty = scanner.nextInt();
                    scanner.nextLine();

                    if (newQty < 0) {
                        System.out.println("Ошибка: количество не может быть отрицательным.");
                        break;
                    } else if (newQty == 0) {
                        // Если количество ноль, по условию задачи предмет удаляется
                        inventory.remove(updateName);
                        System.out.println("Количество стало 0, предмет удален.");
                    } else {
                        inventory.put(updateName, newQty);
                        System.out.println("Количество для \"" + updateName + "\" обновлено.");
                    }
                    break;
                case 3:
                    System.out.print("Введите название предмета для удаления: ");
                    String removeName = scanner.nextLine();
                    if (inventory.remove(removeName) != null) {
                        System.out.println("Предмет \"" + removeName + "\" успешно удален.");
                    } else {
                        System.out.println("Предмет не найден.");
                    }
                    break;
                case 4:
                    System.out.print("Введите название предмета: ");
                    String findName = scanner.nextLine();
                    if (inventory.containsKey(findName)) {
                        System.out.println("Количество \"" + findName + "\": " + inventory.get(findName));
                    } else {
                        System.out.println("Предмет не найден.");
                    }
                    break;
                case 5:
                    System.out.println("Текущий инвентарь:");
                    if (inventory.isEmpty()) {
                        System.out.println("(Пусто)");
                    } else {
                        // entrySet() позволяет перебрать пары ключ-значение.
                        // Благодаря LinkedHashMap вывод будет строго в порядке добавления.
                        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
                            System.out.println(entry.getKey() + " – " + entry.getValue());
                        }
                    }
                    break;
                case 6:
                    System.out.println("Выход из инвентаря.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Неверный ввод. Попробуйте снова.");
            }
        }
    }
}
