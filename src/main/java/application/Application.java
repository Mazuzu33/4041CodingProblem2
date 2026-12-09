package application;

import convexhull.ConvexHull;
import java.util.List;
import java.util.ArrayList;
import java.awt.Point;

public class Application {
    public static void main(String[] args) {
        List<Point> points = new ArrayList<>();
        points.add(new Point(0,0));
        points.add(new Point(0,5));
        points.add(new Point(5,0));
        points.add(new Point(5,5));
        List<Point> polygon = ConvexHull.runConvexHull(points);
        print(points);
    }
}