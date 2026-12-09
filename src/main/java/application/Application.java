package application;

import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

import convexhull.ConvexHull;

public class Application {
    public static void main(String[] args) {
        // A square
        List<Point> newHull;
        List<Point> points1 = new ArrayList<>();
        points1.add(new Point(0,0));
        points1.add(new Point(0,5));
        points1.add(new Point(5,0));
        points1.add(new Point(5,5));
        newHull = ConvexHull.runConvexHull(points1);
        System.out.println(newHull);
        // A square with points inside of it
        List<Point> points2 = new ArrayList<>();
        points2.add(new Point(0,0));
        points2.add(new Point(6,0));
        points2.add(new Point(6,6));
        points2.add(new Point(0,6));
        points2.add(new Point(2,2));
        points2.add(new Point(4,2));
        points2.add(new Point(4,4));
        points2.add(new Point(2,4));
        points2.add(new Point(3,0));
        newHull = ConvexHull.runConvexHull(points2);
        System.out.println(newHull);
        // Collinear points
        List<Point> points3 = new ArrayList<>();
        points3.add(new Point(3,3));
        points3.add(new Point(4,4));
        points3.add(new Point(5,5));
        points3.add(new Point(0,0));
        points3.add(new Point(1,1));
        points3.add(new Point(2,2));
        newHull = ConvexHull.runConvexHull(points3);
        System.out.println(newHull);
        //Only two points
        List<Point> points4 = new ArrayList<>();
        points4.add(new Point(0,0));
        points4.add(new Point(1,1));
        newHull = ConvexHull.runConvexHull(points4);
        System.out.println(newHull);
        //Vertical stack of points
        List<Point> points5 = new ArrayList<>();
        points5.add(new Point(2,0));
        points5.add(new Point(2,3));
        points5.add(new Point(2,7));
        points5.add(new Point(5,1));
        points5.add(new Point(5,6));
        newHull = ConvexHull.runConvexHull(points5);
        System.out.println(newHull);
        //Negative coordinates now
        List<Point> points6 = new ArrayList<>();
        points6.add(new Point(-5, -5));
        points6.add(new Point(5, -5));
        points6.add(new Point(5, 5));
        points6.add(new Point(-5, 5));
        points6.add(new Point(-3, 0));
        points6.add(new Point(0, -3));
        points6.add(new Point(3, 0));
        points6.add(new Point(0, 3));
        newHull = ConvexHull.runConvexHull(points6);
        System.out.println(newHull);
        // Weird polygon
        List<Point> points7 = new ArrayList<>();
        points7.add(new Point(-6, 1));
        points7.add(new Point(-2, 5));
        points7.add(new Point(0, 1));
        points7.add(new Point(2, 7));
        points7.add(new Point(4, 2));
        points7.add(new Point(8, 4));
        points7.add(new Point(5, -4));
        points7.add(new Point(1, -4));
        points7.add(new Point(-3, -4));
        newHull = ConvexHull.runConvexHull(points7);
        System.out.println(newHull);
    }
}