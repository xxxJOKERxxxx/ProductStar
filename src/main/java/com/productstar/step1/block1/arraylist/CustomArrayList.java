package com.productstar.step1.block1.arraylist;

// Интерфейс Iterable<E> позволяет нам использовать наш список в цикле for-each
// <E> - это Generic (обобщение). То есть мы можем создать список строк (String), чисел (Integer) и т.д.
public interface CustomArrayList<E> extends Iterable<E> {

    // Добавляет элемент в конец списка
    boolean add(E element);

    // Удаляет первый встреченный элемент. Возвращает true, если удалил
    boolean remove(E element);

    // Возвращает элемент по индексу (позиции)
    E get(int index);

    // Возвращает количество элементов в списке
    int size();

    // Проверяет, пуст ли список
    boolean isEmpty();

    // Очищает список (удаляет все элементы)
    void clear();

    // Проверяет, есть ли такой элемент в списке
    boolean contains(E element);
}