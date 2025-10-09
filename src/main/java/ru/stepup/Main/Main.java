package ru.stepup.Main;

import ru.stepup.oop1.Point;
import ru.stepup.oop1.Line;
import ru.stepup.oop1.PolyLine;
import ru.stepup.oop2.Fraction;
import ru.stepup.oop2.Student;
import ru.stepup.oop3.ClosedPolyLine;
import ru.stepup.oop3.Measurable;
import ru.stepup.oop3.Point3D;

public class Main {
    public static void main(String[] args) {
        System.out.println("\n-------------------\nТема 6. Задание 1.\n-------------------\n");
        Theme6_Task1();
        System.out.println("\n-------------------\nТема 6. Задание 2.\n-------------------\n");
        Theme6_Task2();
        System.out.println("\n-------------------\nТема 6. Задание 3.\n-------------------\n");
        Theme6_Task3();


        System.out.println("\n-------------------\nТема 7. Задание 1.\n-------------------\n");
        Theme7_Task1();
        System.out.println("\n-------------------\nТема 7. Задание 3.\n-------------------\n");
        Theme7_Task3();

        System.out.println("\n-------------------\nТема 8. Задание 1.\n-------------------\n");
        Theme8_Task1();
        System.out.println("\n-------------------\nТема 8. Задание 2.\n-------------------\n");
        Theme8_Task2();
        System.out.println("\n-------------------\nТема 8. Задание 3.\n-------------------\n");
        Theme8_Task3();
        printLengths();
    }

    public static void Theme6_Task1() {

        Point point1 = new Point(1, 3);
        Point point2 = new Point(1, 3);
        Point point3 = new Point(5, 8);

        System.out.println("Точка 1: " + point1);
        System.out.println("Точка 2: " + point2);
        System.out.println("Точка 3: " + point3);

        System.out.println("Сравнение point1 и point2: " + (point1 == point2));
        System.out.println("Сравнение point1 и point3: " + (point1 == point3));

    }

    public static void Theme6_Task2() {

        Point start1 = new Point(1, 3);
        Point end1 = new Point(5, 8);
        Point start2 = new Point(10, 11);
        Point end2 = new Point(15, 19);

        Line line1 = new Line(start1, end1);
        Line line2 = new Line(start2, end2);
        Line line3 = new Line(end1, start2);

        System.out.println("Исходное состояние line3: " + line3);

        line3.getStart().x = 2;
        line3.getStart().y = 4;
        line3.getEnd().x = 12;
        line3.getEnd().y = 13;

        System.out.println("Измененное состояние line3: " + line3);

        double totalLength = line1.getLength() + line2.getLength() + line3.getLength();
        System.out.println("Суммарная длина всех линий: " + totalLength);
    }

    public static void Theme6_Task3() {
        // Создание ломаной
        Point point1 = new Point(1, 5);
        Point point2 = new Point(2, 8);
        Point point3 = new Point(5, 3);
        Point point4 = new Point(8, 9);
        PolyLine polyLine = new PolyLine(new Point[]{point1, point2, point3, point4});

        // Расчет длины ломаной
        double polyLineLength = polyLine.getLength();
        System.out.println("Длина ломаной: " + polyLineLength);
        System.out.println("-");

        // Получение массива линий
        Line[] lines = polyLine.getLines();
        System.out.println("Линии ломаной:");
        for (Line line : lines) {
            System.out.println(line);
        }
        System.out.println("-");

        // Длина массива линий
        double lineslength = 0;
        for (Line line : lines) {
            lineslength += line.getLength();
        }
        System.out.println("Суммарная длина линий: " + lineslength);
        System.out.println("-");

        // Сравнение длины
        System.out.println("Длины " + (Math.abs(polyLineLength - lineslength) < 0.0001 ? "совпадают" : "не совпадают"));
        System.out.println("-");

        // Изменение точки
        System.out.println("Изменяем точку {2;8} на {12;8}");
        point2.x = 12;
        point2.y = 8;
        System.out.println("-");

        // Проверка изменения точки
        System.out.println("Ломаная после изменения: " + polyLine);
        System.out.println("-");
        System.out.println("Линии после изменения: ");
        for (Line line : lines) {
            System.out.println(line);
        }
        System.out.println("-");

        // Пересчет длин
        double newPolyLineLength = polyLine.getLength();
        double newLinesLength = 0;
        for (Line line : lines) {
            newLinesLength += line.getLength();
        }
        System.out.println("Новая длина ломаной: " + newLinesLength);
        System.out.println("-");
        System.out.println("Новая длина массива линий: " + newPolyLineLength);
    }

    public static void Theme7_Task1() {
        Fraction f1 = new Fraction(1, 3);
        Fraction f2 = new Fraction(2, 5);
        Fraction f3 = new Fraction(7, 8);

        Fraction result = f1.sum(f2).sum(f3).minus(5);

        System.out.println("Результат операции: " + result);
    }

    public static void Theme7_Task3() {
        Student s1 = new Student("Николай");
        s1.addGrade(5);
        s1.addGrade(5);
        s1.addGrade(5);

        Student s2 = new Student("Олег", new int[]{3, 2, 4});

        Student s3 = new Student("Руслан", new int[]{5, 4, 4});
        String name = s3.getName();

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s1.getGrades());
        System.out.println("Имя студента: " + name);

    }

    public static void Theme8_Task1() {
        Point point1 = new Point(1, 2);
        Point point2 = new Point3D(3, 4, 5);

        System.out.println(point1);
        System.out.println(point2);

    }

    public static void Theme8_Task2() {
        Point p1 = new Point(0, 0);
        Point p2 = new Point(3, 0);
        Point p3 = new Point(3, 4);

        PolyLine polyLine = new PolyLine(p1, p2, p3);
        ClosedPolyLine closedPolyLine = new ClosedPolyLine(p1, p2, p3);

        System.out.println("Длина PolyLine: " + polyLine.length());
        System.out.println("Длина ClosedPolyLine: " + closedPolyLine.length());

    }

    public static void Theme8_Task3() {
        Point p1 = new Point(0, 0);
        Point p2 = new Point(3, 0);
        Point p3 = new Point(3, 4);

        PolyLine polyLine = new PolyLine(p1, p2, p3);
        ClosedPolyLine closedPolyLine = new ClosedPolyLine(p1, p2, p3);

        printLengths(polyLine, closedPolyLine);

    }

    public static void printLengths(Measurable... measurables) {
        for (Measurable m : measurables) {
            System.out.println(m + " длина: " + m.getLength());
        }
    }
}


