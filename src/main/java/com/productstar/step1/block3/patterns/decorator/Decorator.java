package com.productstar.step1.block3.patterns.decorator;

// Демонстрация комбинирования декораторов.
public class Decorator {
    public static void main(String[] args) {
        // Пример 1 из задания: шоколадная глазурь + орехи
        Cake cake1 = new NutTopping(new ChocolateTopping(new BasicCake()));
        System.out.println("Описание: " + cake1.getDescription());
        System.out.println("Цена: " + cake1.getCost());

        // Пример 2: карамель + фрукты
        Cake cake2 = new FruitTopping(new CaramelTopping(new BasicCake()));
        System.out.println("Описание: " + cake2.getDescription());
        System.out.println("Цена: " + cake2.getCost());

        // Пример 3: всё сразу, включая новый декоратор WhippedCreamTopping
        Cake cake3 = new WhippedCreamTopping(
                new NutTopping(
                        new FruitTopping(
                                new ChocolateTopping(new BasicCake()))));
        System.out.println("Описание: " + cake3.getDescription());
        System.out.println("Цена: " + cake3.getCost());
    }
}
