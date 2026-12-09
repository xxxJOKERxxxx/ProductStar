package com.productstar.step1.block3.algorithms;

import java.util.Arrays;
import java.util.Random;

public class SortingComparison {

    public static void main(String[] args) {
        // Массив с размерами массивов для тестирования
        int[] sizes = {1000, 10000, 100000};
        Random random = new Random();

        // Проходимся циклом по каждому размеру
        for (int size : sizes) {
            System.out.println("Тестирование массива размером: " + size);

            // random.ints(size, 0, size) генерирует поток случайных чисел от 0 до size
            // .toArray() превращает этот поток в обычный массив int[]
            int[] originalArray = random.ints(size, 0, size).toArray();

            // Arrays.copyOf делает КОПИЮ массива.
            // Это критически важно: bubbleSort и insertionSort меняют массив "на месте" (in-place).
            // Без копии мы бы сортировали уже отсортированный массив, что исказило бы результаты.

            // --- ТЕСТ ПУЗЫРЬКОВОЙ СОРТИРОВКИ ---
            int[] bubbleArray = Arrays.copyOf(originalArray, originalArray.length);
            long bubbleStart = System.nanoTime(); // Фиксируем время начала в наносекундах
            bubbleSort(bubbleArray);
            long bubbleEnd = System.nanoTime();   // Фиксируем время окончания
            System.out.println("Bubble Sort: " + (bubbleEnd - bubbleStart) + " ns");

            // --- ТЕСТ СОРТИРОВКИ ВСТАВКАМИ ---
            int[] insertionArray = Arrays.copyOf(originalArray, originalArray.length);
            long insertionStart = System.nanoTime();
            insertionSort(insertionArray);
            long insertionEnd = System.nanoTime();
            System.out.println("Insertion Sort: " + (insertionEnd - insertionStart) + " ns");

            // --- ТЕСТ ВСТРОЕННОЙ СОРТИРОВКИ JAVA (DUAL-PIVOT QUICKSORT) ---
            int[] javaArray = Arrays.copyOf(originalArray, originalArray.length);
            long javaStart = System.nanoTime();
            Arrays.sort(javaArray);
            long javaEnd = System.nanoTime();
            System.out.println("Arrays.sort(): " + (javaEnd - javaStart) + " ns");

            System.out.println("-----------------------------");
        }
    }

    // Пузырьковая сортировка
    public static void bubbleSort(int[] array) {
        // Внешний цикл отвечает за количество проходов.
        // После каждого прохода самый большой элемент "всплывает" в конец.
        for (int i = 0; i < array.length - 1; i++) {
            // Внутренний цикл сравнивает соседние элементы.
            // array.length - i - 1 нужен, чтобы не проверять уже отсортированную часть в конце.
            for (int j = 0; j < array.length - i - 1; j++) {
                // Если текущий элемент больше следующего — меняем их местами
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }

    // Сортировка вставками
    public static void insertionSort(int[] array) {
        // Начинаем со второго элемента (индекс 1), так как первый считаем отсортированным
        for (int i = 1; i < array.length; i++) {
            int key = array[i]; // Запоминаем текущий элемент
            int j = i - 1;      // Начинаем сравнивать с предыдущим

            // Сдвигаем элементы, которые больше key, на одну позицию вправо.
            // Цикл идет назад, пока не найдем место для вставки key или не дойдем до начала.
            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;
            }
            // Вставляем key на освободившееся место
            array[j + 1] = key;
        }
    }
}
