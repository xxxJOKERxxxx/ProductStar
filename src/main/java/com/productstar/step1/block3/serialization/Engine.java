package com.productstar.step1.block3.serialization;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;

// @XmlRootElement — говорит JAXB, что Engine может быть корневым тегом XML,
// если его сериализовать отдельно от Car
// @XmlAccessorType(XmlAccessType.FIELD) — JAXB работает напрямую с полями,
// а не через геттеры (удобно, когда не хочется вешать @XmlElement на каждый геттер)
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class Engine implements Serializable {
    // serialVersionUID фиксирует версию класса при бинарной сериализации.
    // Если изменить поля класса, а serialVersionUID оставить тем же,
    // Java всё равно попытается прочитать старые данные. Если поменять его —
    // при десериализации полетит InvalidClassException.
    private static final long serialVersionUID = 1L;

    // Аннотация означает, что поле пойдёт в XML как тег <hp>...</hp>
    @XmlElement
    private int hp;

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }
}