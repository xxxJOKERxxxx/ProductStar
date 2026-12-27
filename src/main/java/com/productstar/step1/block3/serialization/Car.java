package com.productstar.step1.block3.serialization;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;

// @XmlRootElement — корневой тег XML для объекта Car (например, <car>...</car>)
// @XmlAccessorType(FIELD) — JAXB сериализует поля напрямую, без геттеров
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class Car implements Serializable {
    private static final long serialVersionUID = 1L;

    @XmlElement
    private String name;

    @XmlElement
    private int year;

    // Вложенный объект. При бинарной сериализации Car автоматически сериализуется и Engine,
    // потому что Engine тоже implements Serializable.
    // Если бы Engine НЕ был Serializable — при записи Car полетел бы NotSerializableException.
    @XmlElement
    private Engine engine;

    @XmlElement
    private String owner;

    @XmlElement
    private int price;

    public Car(String name, int year, Engine engine) {
        this.name = name;
        this.year = year;
        this.engine = engine;
    }

    // Пустой конструктор нужен JAXB: при десериализации XML он создаёт объект
    // без вызова основного конструктора, а потом заполняет поля через рефлексию.
    public Car() {
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public Engine getEngine() { return engine; }
    public void setEngine(Engine engine) { this.engine = engine; }

    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }

    public int getPrice() { return price; }
    public void setPrice(int price) { this.price = price; }
}
