package com.productstar.step1.block3.patterns.decorator;

// Общий контракт для всех тортов и добавок.
// И базовый торт, и любой декоратор реализуют этот интерфейс —
// благодаря этому декоратор может оборачивать что угодно, реализующее Cake.
public interface Cake {
    String getDescription();
    double getCost();
}
