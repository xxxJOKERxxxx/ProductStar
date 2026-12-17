package com.productstar.step1.block3.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamTask {

    // <T> — обобщённый тип (generic), чтобы метод работал с List<String>, List<Integer> и любыми другими
    public static <T> List<T> removeDuplicates(List<T> list) {
        return list.stream()                       // превращаем коллекцию в поток данных
                .distinct()                     // убираем дубликаты, сравнивая элементы через equals()
                .collect(Collectors.toList());  // собираем поток обратно в новый список
    }

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 2, 4, 1, 5, 3, 6);

        System.out.println("Исходный список: " + numbers);
        List<Integer> uniqueNumbers = removeDuplicates(numbers);
        System.out.println("Список без дубликатов: " + uniqueNumbers);
    }
}
