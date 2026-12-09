package com.productstar.step1.block2.practice03;

import java.util.Scanner;

public class Task2_RemoveLetters {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите текст: ");
        String text = scanner.nextLine();

        // [a-zA-Z]   — латинские буквы
        // [а-яА-Я]   — кириллица
        // \s         — пробельные символы (пробел, таб, перенос)
        // :          — двоеточия (в примере из задания их в выводе нет)
        // replaceAll заменяет каждое совпадение на "" — то есть удаляет
        String result = text.replaceAll("[a-zA-Zа-яА-Я\\s:]", "");

        System.out.println("Результат: " + result);
        scanner.close();
    }
}
