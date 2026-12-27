package com.productstar.step1.block3.patterns.decorator;

// Декоратор из условия задачи (в подсказках его не было, но в тексте требуется).
public class CaramelTopping extends CakeDecorator {
    public CaramelTopping(Cake cake) {
        super(cake);
    }

    @Override
    public String getDescription() {
        return cake.getDescription() + ", карамель";
    }

    @Override
    public double getCost() {
        return cake.getCost() + 60.0;
    }
}
