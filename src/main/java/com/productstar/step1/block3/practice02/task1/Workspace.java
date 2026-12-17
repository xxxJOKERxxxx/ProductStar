package com.productstar.step1.block3.practice02.task1;

public class Workspace implements Comparable<Workspace> {
    private final int number;
    private final String type;
    private boolean isAvailable;

    public Workspace(int number, String type) {
        this.number = number;
        this.type = type;
        this.isAvailable = true;
    }

    public int getNumber() {
        return number;
    }

    public String getType() {
        return type;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void markAsBooked() {
        this.isAvailable = false;
    }

    public void markAsAvailable() {
        this.isAvailable = true;
    }

    // Естественный порядок TreeSet: по номеру рабочего места
    @Override
    public int compareTo(Workspace other) {
        return Integer.compare(this.number, other.number);
    }

    // Для корректной работы TreeSet/equals считаем места одинаковыми при совпадении номера
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Workspace)) return false;
        Workspace that = (Workspace) o;
        return number == that.number;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(number);
    }

    @Override
    public String toString() {
        return "№" + number + ", тип: " + type;
    }
}
