package com.productstar.step1.block2.practice03;

import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class Task3_UsernameFormatter {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите имя пользователя: ");
        String username = scanner.nextLine();

        // length() возвращает количество символов в строке
        if (username.length() < 3 || username.length() > 20) {
            System.out.println("Ошибка: имя пользователя должно содержать от 3 до 20 символов");
            scanner.close();
            return;
        }

        // ^[a-zA-Z] — первый символ обязательно латинская буква
        // .*        — далее любые символы (проверяем только начало строки)
        if (!username.matches("^[a-zA-Z].*")) {
            System.out.println("Ошибка: имя пользователя должно начинаться с буквы");
            scanner.close();
            return;
        }

        // ^[a-zA-Z]           — первая буква
        // [a-zA-Z0-9_]{2,19}  — от 2 до 19 символов: буквы, цифры, "_"
        // $                   — конец строки (итого 1 + 2..19 = 3-20 символов)
        String regex = "^[a-zA-Z][a-zA-Z0-9_]{2,19}$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(username);

        if (!matcher.matches()) {
            System.out.println("Ошибка: имя может содержать только буквы, цифры и символ подчёркивания");
            scanner.close();
            return;
        }

        // toLowerCase переводит все буквы в нижний регистр
        String lower = username.toLowerCase();

        // _+ — один или более подряд идущих "_" → заменяем на одиночный "_"
        String formatted = lower.replaceAll("_+", "_");

        System.out.println("Отформатированное имя: " + formatted);
        scanner.close();
    }
}
