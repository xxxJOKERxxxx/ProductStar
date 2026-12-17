package com.productstar.step1.block3.treemap;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class ResultsBoard {

    // TreeMap автоматически сортирует записи по ключу (Float) в порядке возрастания.
    // Ключ — средний балл, значение — имя студента (или несколько имён через ", ").
    private TreeMap<Float, String> scores;

    public ResultsBoard() {
        scores = new TreeMap<>();
    }

    public void addStudent(String name, Float score) {
        // Проверяем, есть ли уже студент с точно таким же баллом
        String existingName = scores.get(score);

        // TreeMap не хранит дубликаты ключей, поэтому при совпадении балла
        // склеиваем имена через запятую в одно значение под тем же ключом
        if (existingName != null) {
            scores.put(score, existingName + ", " + name);
        } else {
            scores.put(score, name);
        }
    }

    public List<String> top3() {
        List<String> topStudents = new ArrayList<>();

        // descendingMap() возвращает представление TreeMap в обратном порядке:
        // от максимального балла к минимальному
        for (Map.Entry<Float, String> entry : scores.descendingMap().entrySet()) {
            // Разбиваем значение обратно на отдельных студентов,
            // если под одним баллом было сохранено несколько имён
            String[] names = entry.getValue().split(", ");

            for (String name : names) {
                topStudents.add(name);

                // Как только набрали 3-х лучших — сразу возвращаем список
                if (topStudents.size() >= 3) {
                    return topStudents;
                }
            }
        }

        return topStudents;
    }

    public static void main(String[] args) {
        ResultsBoard board = new ResultsBoard();

        board.addStudent("Анна", 4.5f);
        board.addStudent("Иван", 3.8f);
        board.addStudent("Мария", 4.9f);
        board.addStudent("Петр", 4.5f); // одинаковый балл с Анной
        board.addStudent("Ольга", 4.1f);

        System.out.println("Топ-3 студента: " + board.top3());
    }
}
