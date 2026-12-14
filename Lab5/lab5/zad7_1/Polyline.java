package lab5.zad7_1;

import java.util.Arrays;

public class Polyline {
    private Point[] points;

    public Polyline(Point[] points) {
        this.points = points;
    }
    @Override
    public String toString() {
        return "Линия " + Arrays.toString(points);
    }
}
