package ru.stepup.oop3;

import ru.stepup.oop1.Point;
import ru.stepup.oop1.PolyLine;


public class ClosedPolyLine extends PolyLine {
    public ClosedPolyLine(Point... points) {
        super(points);
    }

    public double length() {
        double baseLength = super.length();
        if (points.length > 1) {
            double dx = points[points.length - 1].x - points[0].x;
            double dy = points[points.length - 1].y - points[0].y;
            baseLength += Math.sqrt(dx * dx + dy * dy);
        }
        return baseLength;
    }
    public double getLength() {
        return  length();
    }
    public String toString() {
        return "ClosedPolyLine " + java.util.Arrays.toString(points);
    }
}