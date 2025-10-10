package ru.stepup.MethodsByThemes;

import ru.stepup.gheomeyry.Line;
import ru.stepup.gheomeyry.Point;
import ru.stepup.gheomeyry.PolyLine;
import ru.stepup.food.Sauce;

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

    public static void Theme9Task4() {
        Point p1 = new Point(1, 2);
        Point p2 = new Point(3, 4);
        Point p3 = new Point(5, 6);
        PolyLine poly1 = new PolyLine(p1, p2, p3);
        PolyLine poly2 = new PolyLine(new Point(1, 2), new Point(3, 4), new Point(5, 6));

        System.out.println("Длина: " + poly1.length());
        System.out.println("Длины ломаных одинаковые - " + poly1.equals(poly2));
    }

    public static void Theme9Sause() {
        Sauce sauce1 = new Sauce("Шрирача", Sauce.Sharpness.HOT);
        Sauce sauce2 = new Sauce("Горчичный", Sauce.Sharpness.SOFT);
        Sauce sauce3 = new Sauce("Табаско", Sauce.Sharpness.EXPLOSIVE);

        System.out.println(sauce1);
        System.out.println(sauce2);
        System.out.println(sauce3);
    }
}

