package application;

import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

import convexhull.ConvexHull;

public class Application {
    public static void main(String[] args) {
        // Test Case 1: A square with many points in the interior
        List<Point> points1 = new ArrayList<>(List.of(
            new Point(0,0),
            new Point(10,0),
            new Point(10,10),
            new Point(0,10),
            new Point(1,1),
            new Point(9,1),
            new Point(9,9),
            new Point(1,9)
        ));
        String output1 = ConvexHull.runConvexHull(points1);
        System.out.println("----------\nTest Case 1");
        System.out.print(output1);
        // Test Case 2: A line of collinear points
        List<Point> points2 = new ArrayList<>(List.of(
            new Point(3,3),
            new Point(4,4),
            new Point(5,5),
            new Point(0,0),
            new Point(1,1),
            new Point(2,2)
        ));
        System.out.println("----------\nTest Case 2");
        String output2 = ConvexHull.runConvexHull(points2);
        System.out.print(output2);
        //Test Case 3: A weirdly shaped polygon with two obvious outliers
        List<Point> points3 = new ArrayList<>(List.of(
            new Point(6, 6),
            new Point(6, 9),
            new Point(6, 12),
            new Point(6, 15),
            new Point(6, 18),
            new Point(11, 18),
            new Point(11, 13),
            new Point(18, 13),
            new Point(21, 9),
            new Point(15, 6),
            new Point(7, 7),
            new Point(7, 10),
            new Point(7, 13),
            new Point(7, 16),
            new Point(10, 17),
            new Point(10, 12),
            new Point(19, 9),
            new Point(14, 7),
            new Point(11, 10),
            new Point(36, 11),
            new Point(9, 34)
        ));
        System.out.println("----------\nTest Case 3");
        String output3 = ConvexHull.runConvexHull(points3);
        System.out.print(output3);
        //Test Case 4: A tightly clusterd polygon with two obvious outliers
        List<Point> points4 = new ArrayList<>(List.of(
            new Point(10, 13),
            new Point(10, 17),
            new Point(13, 20),
            new Point(17, 20),
            new Point(20, 17),
            new Point(20, 13),
            new Point(17, 10),
            new Point(13, 10),
            new Point(11, 13),
            new Point(11, 17),
            new Point(13, 19),
            new Point(17, 19),
            new Point(19, 17),
            new Point(19, 13),
            new Point(17, 11),
            new Point(13, 11),
            new Point(15, 15),
            new Point(40, 15),
            new Point(15, 42)
        ));
        System.out.println("----------\nTest Case 4");
        String output4 = ConvexHull.runConvexHull(points4);
        System.out.print(output4);
    }
}