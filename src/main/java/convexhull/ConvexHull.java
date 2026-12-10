package convexhull;

import java.awt.Point;
import java.util.Comparator;
import java.util.List;

import graph.HullTree;

public class ConvexHull {
    /**
     * Runs the convex hull algorithm with outlier detection.
     * 
     * @param points the list of points to run the algorithm on
     * @return a string describing the initial and final convex hull
     */
    public static String runConvexHull(List<Point> points) {
        String result = "";
        //If there are less than 3 points, then there is no convex hull
        if (points.size() < 3) {
            return "No hull possible\n";
        }
        // Sorts points in ascending x coordinate. If x coordinate is tied, sort in ascending y coordinate
        points.sort(Comparator.comparingDouble(Point::getX).thenComparingDouble(Point::getY));
        //Build the tree of hulls
        HullTree curHullTree = new HullTree();
        curHullTree.buildTree(points);
        // Merge the hulls of the tree
        curHullTree.mergeHulls();
        // Get the initial hull
        List<Point> curHull = curHullTree.getRoot().getHull();
        double curArea = calcConvexAreaPolygon(curHull);
        // Check if there are less than 3 points
        if (curHull.size() < 3) {
            return "No hull possible\n";
        }
        result += "Initial Hull:\nArea: " + curArea + "\n" + printPoints(curHull);
        // Remove outliers, which are classified as points that make the convex polygon 10% bigger in size
        HullTree nextHullTree;
        List<Point> nextHull;
        double nextArea;
        HullTree minHullTree = null;
        List<Point> minHull;
        double minArea;
        // As long as there are more than 3 points
        while (curHull.size() > 3) {
            minHull = curHull;
            minArea = Double.POSITIVE_INFINITY;
            // Check what the area of the convex polygon would be without a point, and record the point that causes the lowest drop in area
            for (int i = 0; i < curHull.size(); i++) {
                nextHullTree = curHullTree.copyHullTree();
                nextHullTree.recomputeHulls(curHull.get(i));
                nextHull = nextHullTree.getRoot().getHull();
                nextArea = calcConvexAreaPolygon(nextHull);
                if (nextArea < minArea) {
                    minArea = nextArea;
                    minHull = nextHull;
                    minHullTree = nextHullTree;
                }
            }
            // If the area is 20% smaller than the original area, remove it and continue on
            if (minArea <= (0.80) * curArea) {
                curArea = minArea;
                curHull = minHull;
                curHullTree = minHullTree;
                continue;
            }
            //No valid outliers could be found, so break out of the loop
            break;
        }
        result += "Final Hull:\nArea: " + curArea + "\n" + printPoints(curHull);
        return result;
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

    /**
     * Helper method for printing out points.
     * 
     * @param points the list of points
     */
    public static String printPoints(List<Point> points) {
        String result = "Points:";
        Point curPoint;
        for (int i = 0; i < points.size(); i++) {
            curPoint = points.get(i);
            if (i != points.size() - 1) {
                result += String.format(" (%d, %d),", (int) curPoint.getX(), (int) curPoint.getY());
            }
            else {
                result += String.format(" (%d, %d)", (int) curPoint.getX(), (int) curPoint.getY());
            }
        }
        return result += "\n";
    }

}