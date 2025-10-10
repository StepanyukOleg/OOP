package ru.stepup.gheomeyry;

import java.util.Arrays;

public class PolyLine implements Measurable {
    public Point[] points;

    public PolyLine(Point... points) {
        this.points = points;
    }
    //   private Point[] points;
    //   public PolyLine() {
    //      this.points = new Point[0];
    //  }
    //  public PolyLine(Point[] points) {

    //     this.points = Arrays.copyOf(points, points.length);
    //  }
    public String toString() {
        return "Линия " + Arrays.toString(points);
    }

    public Line[] getLines() {
        Line[] lines = new Line[points.length - 1];
        for (int i = 0; i < points.length - 1; i++) {
            lines[i] = new Line(points[i], points[i + 1]);
        }
        return lines;
    }

    // Метод для получения общей длины полилинии
    public double getLength() {
        Line[] lines = getLines();  // Получаем массив линий
        double length = 0;

        // Проходим по всем линиям и суммируем их длины
        for (Line line : lines) {
            length += line.getLength();
        }

        return length;
    }

    public double length() {
        double sum = 0, len1, len2;
        for (int i = 0; i < points.length - 1; i++) {
            len1 = points[i].x - points[i + 1].x;
            len2 = points[i].y - points[i + 1].y;
            sum += Math.sqrt(len1 * len1 + len2 * len2);
        }
        return sum;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        PolyLine other = (PolyLine) obj;
        return Arrays.equals(this.points, other.points);
    }
}