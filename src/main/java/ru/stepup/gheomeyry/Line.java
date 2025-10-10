package ru.stepup.gheomeyry;

public class Line implements Measurable {

    public Point start;
    public Point end;

    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }
    public Line(int s1, int e1, int s2, int e2) {
        this.start = new Point(s1, e1);
        this.end = new Point(s2, e2);
    }
    public double getLength() {
        double dx = end.x - start.x;
        double dy = end.y - start.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    public String toString() {
        return "Линия от " + start + " до " + end;}
    // Метод  вызывается при выводе объекта в System.out.println()

    public Point getStart() {
        return start;
    }

    public Point getEnd() {
        return end;
    }
}
