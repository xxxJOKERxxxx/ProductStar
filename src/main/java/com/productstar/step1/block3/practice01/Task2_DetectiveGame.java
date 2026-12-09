package com.productstar.step1.block3.practice01;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Task2_DetectiveGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Используем Set (HashSet), так как он автоматически
        // запрещает добавление дубликатов (уникальность элементов).
        Set<String> foundEvidence = new HashSet<>();

        // База данных улик (заранее заданная)
        Set<String> database = new HashSet<>();
        database.add("Отпечаток пальца на двери");
        database.add("Волосы на кресле");
        database.add("Окурок на балконе");

        System.out.println("Добро пожаловать в Детективную игру!");

        while (true) {
            System.out.println("\nВыберите действие:");
            System.out.println("1 - Добавить улику");
            System.out.println("2 - Проверить наличие улики");
            System.out.println("3 - Удалить улику");
            System.out.println("4 - Сравнить с базой данных");
            System.out.println("5 - Показать все найденные улики");
            System.out.println("6 - Выход");
            System.out.print("Ваш выбор: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Введите название новой улики: ");
                    String newEvidence = scanner.nextLine();
                    // Метод add() у Set возвращает true, если элемент добавлен,
                    // и false, если такой элемент уже есть в коллекции.
                    if (foundEvidence.add(newEvidence)) {
                        System.out.println("Улика \"" + newEvidence + "\" добавлена.");
                    } else {
                        System.out.println("Такая улика уже есть в списке!");
                    }
                    break;
                case 2:
                    System.out.print("Введите название улики для проверки: ");
                    String checkEvidence = scanner.nextLine();
                    // Метод contains() проверяет наличие элемента за O(1) в HashSet
                    if (foundEvidence.contains(checkEvidence)) {
                        System.out.println("Улика найдена.");
                    } else {
                        System.out.println("Улика не найдена.");
                    }
                    break;
                case 3:
                    System.out.print("Введите название улики для удаления: ");
                    String removeEvidence = scanner.nextLine();
                    if (foundEvidence.remove(removeEvidence)) {
                        System.out.println("Улика \"" + removeEvidence + "\" удалена.");
                    } else {
                        System.out.println("Улика не найдена.");
                    }
                    break;
                case 4:
                    System.out.println("Совпадения с базой данных:");
                    boolean hasMatches = false;
                    // Перебираем найденные улики и проверяем, есть ли они в базе
                    for (String evidence : foundEvidence) {
                        if (database.contains(evidence)) {
                            System.out.println("- " + evidence);
                            hasMatches = true;
                        }
                    }
                    if (!hasMatches) {
                        System.out.println("Совпадений нет.");
                    }
                    break;
                case 5:
                    System.out.println("Найденные улики:");
                    if (foundEvidence.isEmpty()) {
                        System.out.println("(Список пуст)");
                    } else {
                        // Порядок в HashSet не гарантируется, поэтому выводим просто элементы
                        for (String evidence : foundEvidence) {
                            System.out.println("- " + evidence);
                        }
                    }
                    break;
                case 6:
                    System.out.println("Выход из игры.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Неверный ввод. Попробуйте снова.");
            }
        }
    }
}
