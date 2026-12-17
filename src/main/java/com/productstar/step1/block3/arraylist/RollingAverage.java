package com.productstar.step1.block3.arraylist;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RollingAverage {

    // Метод принимает исходный список и длину окна k.
    // Возвращает список средних значений для каждого подмассива длины k.
    public static List<Double> getRollingAverage(ArrayList<Integer> arr, int k) {
        List<Double> result = new ArrayList<>();

        // Количество подмассивов длины k = arr.size() - k + 1.
        // Поэтому последний индекс начала окна: arr.size() - k (включительно).
        for (int i = 0; i <= arr.size() - k; i++) {
            double sum = 0;

            // Внутренний цикл берёт k элементов подряд, начиная с позиции i
            for (int j = i; j < i + k; j++) {
                sum += arr.get(j);
            }

            // sum типа double, поэтому sum / k даёт дробное значение без потери точности
            result.add(sum / k);
        }

        return result;
    }

    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 3, 5));
        int k = 2;

        List<Double> res = getRollingAverage(arr, k);
        System.out.println("arr = " + arr + ", k = " + k);
        System.out.println("res = " + res);
    }
}
