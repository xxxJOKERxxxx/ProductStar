package com.productstar.step1.block3.serialization;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Writer {
    public static void main(String[] args) throws IOException {
        Engine engine = new Engine();
        engine.setHp(150);

        Car fordFocus = new Car("Ford Focus", 2020, engine);
        fordFocus.setOwner("Иван");
        fordFocus.setPrice(1_500_000);

        // Путь относительный: файл car.ser создастся в корне проекта (C:\Users\PC\IdeaProjects\ProductStar.git).
        // В Reader должен быть точно такой же путь, иначе он не найдёт файл.
        File file = new File("car.ser");

        // FileOutputStream пишет байты в файл.
        // ObjectOutputStream поверх него превращает Java-объект в поток байтов (сериализация).
        // try-with-resources автоматически закроет оба потока после выхода из блока.
        try (FileOutputStream fos = new FileOutputStream(file);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            // writeObject рекурсивно обходит все поля объекта и записывает их в файл.
            // Вложенный Engine тоже сериализуется, т.к. implements Serializable.
            oos.writeObject(fordFocus);
        }

        System.out.println("Объект сериализован в " + file.getAbsolutePath());
    }
}
