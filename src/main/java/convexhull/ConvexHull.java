package convexhull;

import java.awt.Point;
import java.util.Comparator;
import java.util.List;

import graph.HullTree;

public class ConvexHull {
    public static List<Point> runConvexHull(List<Point> points) {
        //If there are less than 3 points, then there is no convex hull
        if (points.size() < 3) {
            return null;
        }
        // Sorts points in ascending x coordinate. If x coordinate is tied, sort in ascending y coordinate
        points.sort(Comparator.comparingDouble(Point::getX).thenComparingDouble(Point::getY));
        //Build the tree of hulls
        HullTree hullTree = new HullTree();
        hullTree.buildTree(points);
        // Merge the hulls of the tree
        hullTree.mergeHulls();
        return hullTree.getRoot().getHull();
    }

    /**
     * Calculates the area of a convex polygon.
     * 
     * @param points a list of points in counterclockwise order
     * @return the area of the convex polygon
     */
    public static double calcConvexAreaPolygon(List<Point> points) {
        double area = 0;
        Point curPoint;
        Point nextPoint;
        for (int i = 0; i < points.size(); i++) {
            curPoint = points.get(i);
            if (i == (points.size() - 1)) {
                nextPoint = points.get(0);
            }
            else {
                nextPoint = points.get(i+1);
            }
            area += curPoint.getX() * nextPoint.getY() - curPoint.getY() * nextPoint.getX();
        }
        area = 0.5 * Math.abs(area);
        return area;
    }


}