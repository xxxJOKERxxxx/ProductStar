package com.productstar.step1.block3.patterns.decorator;

public class NutTopping extends CakeDecorator {
    public NutTopping(Cake cake) {
        super(cake);
    }

    @Override
    public String getDescription() {
        return cake.getDescription() + ", орехи";
    }

    @Override
    public double getCost() {
        return cake.getCost() + 40.0;
    }
}
