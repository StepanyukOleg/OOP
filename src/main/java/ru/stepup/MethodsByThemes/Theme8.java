package ru.stepup.MethodsByThemes;

import ru.stepup.gheomeyry.Point;
import ru.stepup.gheomeyry.PolyLine;
import ru.stepup.gheomeyry.ClosedPolyLine;
import ru.stepup.gheomeyry.Measurable;
import ru.stepup.gheomeyry.Point3D;
import ru.stepup.arithmetic.Fraction;
import ru.stepup.arithmetic.RaisPow;

public class Theme8 {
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

    public static void Theme8_Task5() {
        Fraction A = new Fraction(1000000, 33);

        System.out.println(A.intValue());
        System.out.println(A.longValue());
        System.out.println(A.floatValue());
        System.out.println(A.doubleValue());
        System.out.println(A);
    }

    public static double sumAll(Number... numbers) {
        double sum = 0.0;
        for (Number n : numbers) {
            sum += n.doubleValue();
        }
        return sum;
    }
    public static void Theme8P2_Task3(String[] args) {
        if (args.length < 2) {
        System.out.println("Передайте параметры командной строки.");
        return;
    }
    double result = RaisPow.powerFromStrings(args[0], args[1]);
        System.out.println("Результат: " + result);
}
}


