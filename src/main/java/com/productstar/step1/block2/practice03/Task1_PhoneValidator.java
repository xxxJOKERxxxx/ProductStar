package com.productstar.step1.block2.practice03;

import java.util.Scanner;
import java.util.regex.Pattern;

public class Task1_PhoneValidator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите номер телефона: ");
        String phone = scanner.nextLine();

        // ^\+                     — обязательный "+" в начале
        // \d{1,3}                 — код страны (1-3 цифры)
        // (?:\s|-)?               — необязательный разделитель: пробел ИЛИ дефис
        // \d{1,3}                 — код города/оператора (1-3 цифры)
        // (?:\s|-)?               — ещё один необязательный разделитель
        // \d(?:(?:\s|-)?\d){4,7}  — основной номер: 1 цифра + ещё 4-7 цифр,
        //                           между цифрами допустим пробел или дефис
        //                           (итого 5-8 цифр, как в примерах +7 999 123-45-67)
        // $                       — конец строки
        String regex = "^\\+\\d{1,3}(?:\\s|-)?\\d{1,3}(?:\\s|-)?\\d(?:(?:\\s|-)?\\d){4,7}$";

        // compile собирает шаблон один раз
        Pattern pattern = Pattern.compile(regex);

        // matches() требует совпадения ВСЕЙ строки с шаблоном
        boolean isValid = pattern.matcher(phone).matches();

        System.out.println(isValid ? "Номер валиден: " + phone : "Номер НЕвалиден: " + phone);
        scanner.close();
    }
}
