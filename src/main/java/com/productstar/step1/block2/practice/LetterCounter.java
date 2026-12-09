package com.productstar.step1.block2.practice;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class LetterCounter {

    // Отдельный метод для подсчета количества букв
    public static int countLetters(String text) {
        // Компилируем регулярное выражение для поиска букв (русских и латинских, в любом регистре)
        Pattern pattern = Pattern.compile("[a-zA-Zа-яА-Я]");
        Matcher matcher = pattern.matcher(text);

        int count = 0;
        // Ищем совпадения, пока они есть
        while (matcher.find()) {
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите строку:");
        String input = scanner.nextLine();

        // Вызываем наш метод и получаем результат
        int lettersCount = countLetters(input);

        System.out.println("Количество букв: " + lettersCount);

        scanner.close();
    }
}
