package com.productstar.step1.block3.patterns.decorator;

// Конкретный декоратор: добавляет шоколадную глазурь (+50.0 к стоимости).
public class ChocolateTopping extends CakeDecorator {
    public ChocolateTopping(Cake cake) {
        super(cake);
    }

    @Override
    public String getDescription() {
        // Берём описание обёрнутого торта и дописываем свой ингредиент
        return cake.getDescription() + ", шоколадная глазурь";
    }

    @Override
    public double getCost() {
        return cake.getCost() + 50.0;
    }
}