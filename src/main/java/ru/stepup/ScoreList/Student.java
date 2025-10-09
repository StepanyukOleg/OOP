package ru.stepup.ScoreList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Student {
    private final String name;
    private final List<Integer> grades;

    //Конструктор для имени
    public Student(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Необходимо ввести имя");
        }
        this.name = name;
        this.grades = new ArrayList<>();

    }

    //Конструктор для имени и массива оценок
    public Student(String name, int[] gradesArray) {
        this(name);
        if (gradesArray != null) {
            for (int grade : gradesArray) {
                addGrade(grade);
            }
        }
    }

    //Добавление оценки
    public void addGrade(int grade) {
        if (grade < 2 || grade > 5) {
            throw new IllegalArgumentException("Оценка должна быть в диапазоне от 2 до 5");
        }
        grades.add(grade);
    }

    //Получение имени
    public String getName() {
        return name;
    }

    //ПОлучение копии списка оценок
    public List<Integer> getGrades() {
        return Collections.unmodifiableList(grades);
    }

    //Текстовое представление
    public String toString() {
        return name + ": " + grades.toString();
    }
}