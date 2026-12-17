package com.productstar.step1.block3.practice02.task1;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import java.util.TreeSet;

/*
Пример вывода программы:

Добавлено рабочее место: №1, тип: стандартное.
Добавлено рабочее место: №2, тип: переговорная комната.

Зарегистрирован новый пользователь: Иван Иванов.
Зарегистрирован новый пользователь: Анна Смирнова.

Иван Иванов бронирует рабочее место №1.
Анна Смирнова бронирует рабочее место №2.

Список доступных рабочих мест:
[пусто]

Иван Иванов отменяет бронирование рабочего места №1.

Список доступных рабочих мест:
1. №1, тип: стандартное.
*/
public class CoworkingSystem implements BookingOperations {

    // TreeSet хранит все рабочие места в отсортированном по номеру порядке
    private final TreeSet<Workspace> allWorkspaces;
    // Ключ — пользователь (отсортирован по фамилии/имени), значение — его TreeSet мест
    private final TreeMap<User, TreeSet<Workspace>> bookings;

    public CoworkingSystem() {
        this.allWorkspaces = new TreeSet<>();
        this.bookings = new TreeMap<>();
    }

    public void addWorkspace(Workspace workspace) {
        allWorkspaces.add(workspace);
        System.out.println("Добавлено рабочее место: " + workspace + ".");
    }

    public void removeWorkspace(Workspace workspace) {
        allWorkspaces.remove(workspace);
        // Удаляем это место из бронирований всех пользователей
        for (TreeSet<Workspace> userWorkspaces : bookings.values()) {
            userWorkspaces.remove(workspace);
        }
    }

    public void registerUser(User user) {
        // Регистрируем пользователя с пустым списком бронирований
        bookings.putIfAbsent(user, new TreeSet<>());
        System.out.println("Зарегистрирован новый пользователь: " + user + ".");
    }

    @Override
    public void bookWorkspace(User user, Workspace workspace)
            throws UserNotRegisteredException, WorkspaceNotAvailableException {
        if (!bookings.containsKey(user)) {
            throw new UserNotRegisteredException("Пользователь " + user + " не зарегистрирован в системе.");
        }
        if (!workspace.isAvailable()) {
            throw new WorkspaceNotAvailableException("Рабочее место " + workspace + " уже занято.");
        }

        System.out.println(user + " бронирует рабочее место №" + workspace.getNumber() + ".");
        workspace.markAsBooked();
        user.bookWorkspace(workspace);
        bookings.get(user).add(workspace);
    }

    @Override
    public void cancelBooking(User user, Workspace workspace) throws UserNotRegisteredException {
        if (!bookings.containsKey(user)) {
            throw new UserNotRegisteredException("Пользователь " + user + " не зарегистрирован в системе.");
        }

        System.out.println(user + " отменяет бронирование рабочего места №" + workspace.getNumber() + ".");
        workspace.markAsAvailable();
        user.cancelBooking(workspace);
        bookings.get(user).remove(workspace);
    }

    public void showAvailableWorkspaces() {
        System.out.println("Список доступных рабочих мест:");
        List<Workspace> available = new ArrayList<>();
        for (Workspace w : allWorkspaces) {
            if (w.isAvailable()) {
                available.add(w);
            }
        }
        if (available.isEmpty()) {
            System.out.println("[пусто]");
        } else {
            for (int i = 0; i < available.size(); i++) {
                System.out.println((i + 1) + ". " + available.get(i) + ".");
            }
        }
    }

    public static void main(String[] args) {
        CoworkingSystem system = new CoworkingSystem();

        Workspace w1 = new Workspace(1, "стандартное");
        Workspace w2 = new Workspace(2, "переговорная комната");

        system.addWorkspace(w1);
        system.addWorkspace(w2);
        System.out.println();

        User ivan = new User("Иван", "Иванов");
        User anna = new User("Анна", "Смирнова");

        system.registerUser(ivan);
        system.registerUser(anna);
        System.out.println();

        try {
            system.bookWorkspace(ivan, w1);
            system.bookWorkspace(anna, w2);
            System.out.println();

            system.showAvailableWorkspaces();
            System.out.println();

            // Проверка исключения при повторной попытке занять занятое место
            try {
                system.bookWorkspace(ivan, w2);
            } catch (WorkspaceNotAvailableException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }

            system.cancelBooking(ivan, w1);
            System.out.println();

            system.showAvailableWorkspaces();

            // Проверка исключения для незарегистрированного пользователя
            User stranger = new User("Пётр", "Петров");
            try {
                system.bookWorkspace(stranger, w1);
            } catch (UserNotRegisteredException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }

        } catch (UserNotRegisteredException | WorkspaceNotAvailableException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
