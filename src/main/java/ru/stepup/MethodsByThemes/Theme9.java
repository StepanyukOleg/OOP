package ru.stepup.MethodsByThemes;
import ru.stepup.gheomeyry.*;

public class Theme9 {
    public static void Theme9Task2() {
    Point p1 = new Point(5, 10);
    Point p2 = new Point(5, 10);
    Point p3 = p1.clone();

    System.out.println(p1.equals(p2));
    System.out.println(p1 == p2);
    System.out.println(p3);
}
}

