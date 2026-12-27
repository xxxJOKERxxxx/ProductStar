package com.productstar.step1.block3.serialization;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import java.io.File;

public class CarXml {
    public static void main(String[] args) throws JAXBException {
        Engine engine = new Engine();
        engine.setHp(250);

        Car miura = new Car("Miura", 1966, engine);
        miura.setOwner("Евгений");
        miura.setPrice(3_200_000);

        // Относительный путь — файл появится в корне проекта
        File file = new File("miura.xml");

        // JAXBContext — точка входа JAXB. По классу Car он сканирует аннотации @XmlRootElement/@XmlElement
        // и строит метаданные для всех связанных классов (включая Engine).
        // newInstance(...) — фабричный метод, потому что конструктор контекста скрыт.
        JAXBContext context = JAXBContext.newInstance(Car.class);

        // Marshaller — компонент, который превращает объект в XML.
        // createMarshaller() создаёт новый экземпляр на основе метаданных контекста.
        Marshaller marshaller = context.createMarshaller();
        // Включаем "pretty-print", чтобы XML был с отступами и переносами строк —
        // так его удобнее читать глазами.
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, Boolean.TRUE);
        // marshal(obj, file) — сериализация объекта в указанный файл
        marshaller.marshal(miura, file);

        // Unmarshaller — обратная операция: XML -> объект.
        // Возвращает Object, поэтому нужен каст к Car.
        Unmarshaller unmarshaller = context.createUnmarshaller();
        Car savedMiura = (Car) unmarshaller.unmarshal(file);

        System.out.println("name: " + savedMiura.getName());
        System.out.println("year: " + savedMiura.getYear());
        System.out.println("engine.hp: " + savedMiura.getEngine().getHp());
        System.out.println("owner: " + savedMiura.getOwner());
        System.out.println("price: " + savedMiura.getPrice());
    }
}
