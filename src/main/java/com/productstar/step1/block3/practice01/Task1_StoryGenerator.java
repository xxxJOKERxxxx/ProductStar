package com.productstar.step1.block3.practice01;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Task1_StoryGenerator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // Создаем коллекции ArrayList для хранения исходных данных
        ArrayList<String> characters = new ArrayList<>();
        ArrayList<String> actions = new ArrayList<>();
        ArrayList<String> places = new ArrayList<>();
        ArrayList<String> stories = new ArrayList<>(); // Сюда сохраняем сгенерированные истории

        // Инициализация базовых данных
        characters.add("Гном");
        characters.add("Принцесса");
        characters.add("Робот");

        actions.add("танцует");
        actions.add("летает");
        actions.add("сражается");

        places.add("в лесу");
        places.add("на кухне");
        places.add("в космосе");

        System.out.println("Добро пожаловать в Генератор случайных историй!");
        System.out.println("У нас есть персонажи (" + characters.size() + " шт.), действия ("
                + actions.size() + " шт.), места (" + places.size() + " шт.).");

        // Бесконечный цикл для работы меню, пока пользователь не выберет выход (пункт 6)
        while (true) {
            System.out.println("\nВыберите пункт:");
            System.out.println("1 - Добавить персонажа");
            System.out.println("2 - Добавить действие");
            System.out.println("3 - Добавить место");
            System.out.println("4 - Сгенерировать историю");
            System.out.println("5 - Посмотреть все истории");
            System.out.println("6 - Выход");
            System.out.print("Ваш выбор: ");

            // nextInt() читает только число, но оставляет символ перевода строки (\n) в буфере.
            // Поэтому следующий nextLine() может прочитать пустую строку.
            // Чтобы этого избежать, вызываем scanner.nextLine() сразу после nextInt().
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Введите имя нового персонажа: ");
                    characters.add(scanner.nextLine());
                    System.out.println("Персонаж добавлен! Теперь их: " + characters.size());
                    break;
                case 2:
                    System.out.print("Введите новое действие: ");
                    actions.add(scanner.nextLine());
                    System.out.println("Действие добавлено! Теперь их: " + actions.size());
                    break;
                case 3:
                    System.out.print("Введите новое место: ");
                    places.add(scanner.nextLine());
                    System.out.println("Место добавлено! Теперь их: " + places.size());
                    break;
                case 4:
                    // random.nextInt(limit) возвращает случайное число от 0 до limit-1 (включительно).
                    // Мы используем его как индекс для получения случайного элемента из списка.
                    String randomCharacter = characters.get(random.nextInt(characters.size()));
                    String randomAction = actions.get(random.nextInt(actions.size()));
                    String randomPlace = places.get(random.nextInt(places.size()));

                    // Собираем строку по шаблону "<персонаж> <действие> <место>"
                    String story = randomCharacter + " " + randomAction + " " + randomPlace;

                    stories.add(story); // Сохраняем в общий список
                    System.out.println("Сгенерированная история: " + story);
                    break;
                case 5:
                    System.out.println("Истории:");
                    // Если список пуст, цикл for не выполнится, и мы это обработаем
                    if (stories.isEmpty()) {
                        System.out.println("(Список пуст)");
                    } else {
                        // Перебираем по индексу, чтобы вывести порядковый номер (i + 1)
                        for (int i = 0; i < stories.size(); i++) {
                            System.out.println((i + 1) + ") " + stories.get(i));
                        }
                    }
                    break;
                case 6:
                    System.out.println("Завершение работы. До свидания!");
                    scanner.close();
                    return; // Выходим из метода main полностью
                default:
                    System.out.println("Неверный ввод. Попробуйте снова.");
            }
        }
    }
}