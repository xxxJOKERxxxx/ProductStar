package com.productstar.step1.block3.patterns.decorator;

// Дополнительный декоратор по заданию ("попробуйте добавить новый декоратор").
public class WhippedCreamTopping extends CakeDecorator {
    public WhippedCreamTopping(Cake cake) {
        super(cake);
    }

    @Override
    public String getDescription() {
        return cake.getDescription() + ", взбитые сливки";
    }

    @Override
    public double getCost() {
        return cake.getCost() + 30.0;
    }
}
