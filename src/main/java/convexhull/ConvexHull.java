package convexhull;

import java.awt.Point;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import graph.HullTree;

public class ConvexHull {
    public static ArrayList<Point> runConvexHull(List<Point> points) {
        //If there are less than 3 points, then there is no convex hull
        if (points.size() < 3) {
            return null;
        }
        // Sorts points in ascending x coordinate. If x coordinate is tied, sort in ascending y coordinate
        points.sort(Comparator.comparingDouble(Point::getX).thenComparingDouble(Point::getY));
        //Build the tree of hulls
        HullTree hullTree = new HullTree();
        hullTree.buildTree(points);
        
        return null;
    }


}