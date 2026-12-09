package com.productstar.step1.block3.hashmap;

import java.util.HashMap;
import java.util.Map;

public class MapInverter {

    public static void main(String[] args) {
        // Создаем исходную карту, где ключ - Integer (например, ID), а значение - String (имя)
        HashMap<Integer, String> originalMap = new HashMap<>();
        originalMap.put(10, "Igor");
        originalMap.put(20, "Anton");
        originalMap.put(30, "Elena");

        System.out.println("Before: " + originalMap);

        // Вызываем наш метод и сохраняем результат в новую переменную
        HashMap<String, Integer> invertedMap = inverseKeysAndValues(originalMap);

        System.out.println("After: " + invertedMap);
    }

    public static HashMap<String, Integer> inverseKeysAndValues(HashMap<Integer, String> mp) {
        // Создаем новую карту, где типы ключа и значения поменялись местами
        HashMap<String, Integer> resultMap = new HashMap<>();

        // entrySet() возвращает набор всех пар (ключ-значение) из карты.
        // Мы перебираем их в цикле for-each, где entry - это одна пара.
        for (Map.Entry<Integer, String> entry : mp.entrySet()) {
            // ВАЖНЫЙ МОМЕНТ: ключи в HashMap должны быть уникальными.
            // Если в исходной карте было два одинаковых значения (например, два раза "Igor"),
            // то при инверсии второе значение перезапишет первое, так как станет одинаковым ключом.
            // В данном примере значения уникальны, поэтому всё ок.
            resultMap.put(entry.getValue(), entry.getKey());
        }

        return resultMap;
    }
}