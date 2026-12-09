package com.productstar.step1.block2.strings; // пакет (папка), где лежит класс

public class Task40_ContainsDigit { // объявление класса

    public static void main(String[] args) { // главный метод, с него начинается программа
        String text = "Hello 123"; // объявляем переменную text типа String, кладём "Hello 123"
        boolean result = containsDigit(text); // вызываем метод containsDigit, передаём аргумент text
        // метод вернёт boolean (true/false), кладём в result
        System.out.println(result); // выводим result на экран
    }

    // Объявление метода containsDigit
    // public static — модификаторы
    // boolean — тип возврата (вернёт true или false)
    // containsDigit — имя метода
    // (String text) — параметр: метод принимает строку text
    public static boolean containsDigit(String text) {
        // Цикл от i = 0 до i < text.length()
        // i++ — увеличиваем i на 1 каждый шаг
        for (int i = 0; i < text.length(); i++) {
            // char c = text.charAt(i) — берём символ из text на позиции i
            // и кладём в переменную c типа char
            char c = text.charAt(i);
            // if (c >= '0' && c <= '9') — проверяем: c от '0' до '9'?
            // && — логическое И (оба условия должны быть true)
            if (c >= '0' && c <= '9') {
                // return true — нашли цифру, возвращаем true, выходим из метода
                return true;
            }
        }
        // Если цикл закончился, а цифру не нашли — возвращаем false
        return false;
    }
}