package com.productstar.step1.block3.patterns.decorator;

// Базовый компонент — обычный торт без добавок.
// Его код мы НЕ меняем при добавлении новых топпингов (принцип OCP).
public class BasicCake implements Cake {
    @Override
    public String getDescription() {
        return "Обычный торт";
    }

    @Override
    public double getCost() {
        return 200.0;
    }
}
