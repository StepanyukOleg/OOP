package ru.stepup.MethodsByThemes;

import ru.stepup.gheomeyry.Line;
import ru.stepup.gheomeyry.Point;

public class Theme9 {
    public static void Theme9Task2() {
        Point p1 = new Point(5, 10);
        Point p2 = new Point(5, 10);
        Point p3 = p1.clone();

        System.out.println(p1.equals(p2));
        System.out.println(p1 == p2);
        System.out.println(p3);
    }

    public static void Theme9Task3() {
        Point p1 = new Point(1, 2);
        Point p2 = new Point(3, 4);
        Line original = new Line(p1, p2);
        Line cloned = original.clone();

        System.out.println(original.equals(cloned));
        System.out.println(original == cloned);
        System.out.println(original.start == cloned.start);

    }
}

