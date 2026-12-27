package com.productstar.step1.block3.patterns.decorator;

public class FruitTopping extends CakeDecorator {
    public FruitTopping(Cake cake) {
        super(cake);
    }

    @Override
    public String getDescription() {
        return cake.getDescription() + ", фрукты";
    }

    @Override
    public double getCost() {
        return cake.getCost() + 70.0;
    }
}