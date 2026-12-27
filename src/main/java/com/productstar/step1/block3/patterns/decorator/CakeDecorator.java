package com.productstar.step1.block3.patterns.decorator;

// Абстрактный декоратор: хранит ссылку на обёрнутый Cake
// и по умолчанию делегирует ему вызовы getDescription()/getCost().
// Конкретные декораторы будут переопределять только то, что меняют.
public abstract class CakeDecorator implements Cake {

    // protected — чтобы наследники (ChocolateTopping и др.) могли обращаться к cake
    protected final Cake cake;

    public CakeDecorator(Cake cake) {
        this.cake = cake;
    }

    @Override
    public String getDescription() {
        return cake.getDescription();
    }

    @Override
    public double getCost() {
        return cake.getCost();
    }
}
