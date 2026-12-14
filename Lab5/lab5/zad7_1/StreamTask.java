package lab5.zad7_1;

import java.util.List;
import java.util.Comparator;

public class StreamTask {
    public static Polyline createPolyline(List<Point> points) {
        Point[] result = points.stream()
                .distinct()
                .sorted(Comparator.comparingInt(Point::getX))
                .map(p -> new Point(p.getX(), Math.abs(p.getY())))
                .toArray(Point[]::new);
        return new Polyline(result);
    }
}
