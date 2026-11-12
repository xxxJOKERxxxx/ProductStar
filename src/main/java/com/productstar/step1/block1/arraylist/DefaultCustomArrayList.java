package com.productstar.step1.block1.arraylist;

import java.util.Iterator;
import java.util.NoSuchElementException;

// Класс реализует наш интерфейс. <E> - тип данных, который мы будем хранить.
public class DefaultCustomArrayList<E> implements CustomArrayList<E> {

    // 1. Внутренний массив, где мы храним данные.
    // Object[] - потому что мы не знаем заранее, что это будет (String или Integer).
    // Мы не можем создать E[] напрямую в Java, поэтому создаем Object[] и приводим типы.
    private Object[] elements;

    // 2. Текущее количество элементов (не путать с длиной массива!)
    private int size;

    // 3. Начальная вместимость (если не указана). 10 - стандарт для ArrayList в Java.
    private static final int DEFAULT_CAPACITY = 10;

    // Конструктор по умолчанию
    public DefaultCustomArrayList() {
        // Создаем массив размером 10
        this.elements = new Object[DEFAULT_CAPACITY];
        this.size = 0;
    }

    // Конструктор, если мы хотим сразу задать размер (например, если знаем, что будет 100 элементов)
    public DefaultCustomArrayList(int initialCapacity) {
        if (initialCapacity < 0) {
            throw new IllegalArgumentException("Начальная вместимость не может быть отрицательной");
        }
        this.elements = new Object[initialCapacity];
        this.size = 0;
    }

    @Override
    public boolean add(E element) {
        // Перед добавлением проверяем: не закончилось ли место в массиве?
        // Если size == elements.length, значит массив полон (все ячейки заняты).
        if (size == elements.length) {
            // Вызываем метод расширения массива (увеличиваем в 2 раза)
            grow();
        }
        // Кладем элемент в свободную ячейку (индекс size, так как индексы с 0)
        elements[size] = element;
        // Увеличиваем счетчик элементов
        size++;
        return true; // Всегда возвращаем true, как в обычном ArrayList
    }

    // Вспомогательный метод для расширения массива (не входит в интерфейс, но нужен для работы)
    private void grow() {
        // Новая длина = старая длина * 1.5 (или * 2, как в классическом ArrayList)
        int newCapacity = elements.length * 2; // Возьмем *2 для простоты
        // Создаем новый массив большего размера
        Object[] newElements = new Object[newCapacity];
        // Копируем старые данные в новый массив
        // System.arraycopy(откуда, с какого индекса, куда, с какого индекса, сколько)
        System.arraycopy(elements, 0, newElements, 0, size);
        // Заменяем старый массив новым
        this.elements = newElements;
    }

    @Override
    public boolean remove(E element) {
        // 1. Ищем индекс элемента, который нужно удалить
        int index = indexOf(element);
        if (index == -1) {
            // Если не нашли, возвращаем false
            return false;
        }
        // 2. Сдвигаем все элементы после найденного влево на одну позицию
        // Например, было [A, B, C, D]. Удаляем B (индекс 1).
        // Нужно, чтобы C встало на место B, а D на место C.
        // System.arraycopy(откуда, с какого индекса, куда, с какого индекса, сколько)
        // Копируем с (index + 1) в index, количество = size - index - 1
        System.arraycopy(elements, index + 1, elements, index, size - index - 1);

        // 3. Обнуляем последнюю ячейку (чтобы сборщик мусора мог её удалить, и не было дублей)
        elements[size - 1] = null;
        // 4. Уменьшаем размер
        size--;
        return true;
    }

    // Вспомогательный метод для поиска индекса элемента
    private int indexOf(E element) {
        // Проходим по всем элементам от 0 до size
        for (int i = 0; i < size; i++) {
            // Сравниваем элементы. Если элемент null, нужно проверять через ==, иначе через equals.
            if (element == null) {
                if (elements[i] == null) {
                    return i;
                }
            } else if (element.equals(elements[i])) {
                return i;
            }
        }
        return -1; // Если не нашли
    }

    @Override
    public E get(int index) {
        // Проверяем, не вышли ли мы за пределы (например, просим 5-й элемент, а их всего 3)
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Индекс: " + index + ", Размер: " + size);
        }
        // Возвращаем элемент. Так как массив типа Object, нужно привести к типу E (каст)
        return (E) elements[index];
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        // Если size равен 0, значит пусто
        return size == 0;
    }

    @Override
    public void clear() {
        // Проходим по всем элементам и зануляем их
        for (int i = 0; i < size; i++) {
            elements[i] = null;
        }
        // Сбрасываем счетчик
        size = 0;
    }

    @Override
    public boolean contains(E element) {
        // Используем наш вспомогательный метод indexOf
        return indexOf(element) != -1;
    }

    // Реализация метода iterator() для работы for-each
    @Override
    public Iterator<E> iterator() {
        // Возвращаем новый объект-итератор, который умеет ходить по нашему списку
        return new Iterator<E>() {
            // Индекс текущего элемента, который мы будем выдавать
            private int currentIndex = 0;

            // Есть ли еще элементы?
            @Override
            public boolean hasNext() {
                return currentIndex < size;
            }

            // Получить следующий элемент
            @Override
            public E next() {
                if (!hasNext()) {
                    throw new NoSuchElementException("Элементов больше нет");
                }
                // Возвращаем элемент и сдвигаем индекс вперед
                return (E) elements[currentIndex++];
            }
        };
    }
}