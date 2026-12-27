package com.productstar.step1.block3.serialization;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Reader {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        // Тот же путь, что и в Writer — иначе FileNotFoundException
        File file = new File("car.ser");

        // FileInputStream читает байты из файла.
        // ObjectInputStream умеет восстанавливать Java-объекты из байтового потока.
        try (FileInputStream fis = new FileInputStream(file);
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            // readObject() возвращает тип Object, поэтому нужен каст к Car.
            // ClassNotFoundException бросается, если класс Car не найдётся в classpath
            // на момент чтения (например, файл сериализовали в другом проекте).
            Car car = (Car) ois.readObject();

            System.out.println("name: " + car.getName());
            System.out.println("year: " + car.getYear());
            // Обращаемся к вложенному объекту цепочкой геттеров: car.getEngine().getHp()
            System.out.println("engine.hp: " + car.getEngine().getHp());
            System.out.println("owner: " + car.getOwner());
            System.out.println("price: " + car.getPrice());
        }
    }
}