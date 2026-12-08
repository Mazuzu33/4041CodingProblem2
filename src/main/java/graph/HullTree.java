package graph;

import java.awt.Point;
import java.util.List;
import java.DOuble;
import java.util.ArrayList;

public class HullTree {
    private HullNode root;

    /**
     * Constructor for a hull tree.
     */
    public HullTree() {
        root = new HullNode(null, null, null);
    }

    public HullNode getRoot() {
        return root;
    }

    /** 
     * Constructs a hull tree's nodes given a list of points sorted first in ascending order by x and then in ascending order by y.
     * 
     * @param points the sorted list of points
     */
    public void buildTree(List<Point> points) {
        buildNodeRelations(points, root);
    }

    /**
     * Helper function for buildTree that builds an individual nodes children and sets its hull if it is a leaf node.
     * 
     * @param points the sorted list of points
     * @param node the starting node
     */
    public void buildNodeRelations(List<Point> points, HullNode node) {
        // Base case for if there is only 1 point left in the list
        if (points.size() == 1) {
            node.setHull(points);
            return;
        } 
        // Create a new left child node and right child node
        HullNode leftChild = new HullNode(node, null, null);
        HullNode rightChild = new HullNode(node, null, null);
        node.setLeftChild(leftChild);
        node.setRightChild(rightChild);
        // Recursively call on the child nodes with the two halves of the list
        int middle_index = points.size() / 2;
        buildNodeRelations(points.subList(0, middle_index), leftChild);
        buildNodeRelations(points.subList(middle_index, points.size()), rightChild);
    }

    public void mergeHulls(HullNode node) {
        HullNode leftChild = node.getLeftChild();
        HullNode rightChild = node.getRightChild();
        // Stop recursively calling once a leaf node is reached
        if (leftChild == null || rightChild == null) {
            return;
        }
        // If children nodes haven't got their merged hulls yet, recursively call on them
        if (leftChild.getHull().size() == 0) {
            mergeHulls(leftChild);
        }
        if (rightChild.getHull().size() == 0) {
            mergeHulls(rightChild);
        }
        List<Point> leftChildHull = leftChild.getHull();
        List<Point> rightChildHull = rightChild.getHull();
        // In the case where neither hull contains more than 2 points, check if they lie on the same line. If they do, the new hull is just the two end points of the line
        if (leftChildHull.size() <= 2 && rightChildHull.size() <= 2) {
            // Check if the slope of every 
            boolean sameSlope = true;
            double slope = (rightChildHull.get(0).getY() - leftChildHull.get(0).getY()) / (rightChildHull.get(0).getX() - leftChildHull.get(0).getX());
            double curSlope;
            for (int i = 0; i < leftChildHull.size(); i++) {
                for (int j = 0; j < rightChildHull.size(); j++) {
                    if (i != 0 && j != 0) {
                        curSlope = (rightChildHull.get(j).getY() - leftChildHull.get(i).getY()) / (rightChildHull.get(j).getX() - leftChildHull.get(i).getX());
                        if (slope != curSlope) {
                            sameSlope = false;
                        }
                    }        
                }
            }
            if (sameSlope) {
                List<Point> newHull = new ArrayList<>();
                newHull.add(leftChildHull.get(0));
                newHull.add(rightChildHull.get(rightChildHull.size() - 1));
                node.setHull(newHull);
            }
        }
        //Proceed with the merge
        // Create an upper and lower tangent
        Point leftUpperTangent = leftChildHull.get(leftChildHull.size() - 1);
        Point leftLowerTangent = leftUpperTangent;
        Point rightUpperTangent = rightChildHull.get(0);
        Point rightLowerTangent = rightUpperTangent;
        // For the upper tangent, keep moving the left point counter-clockwise as long as it sits above the current tangent.
        // Keep moving the right point clockwise as long as it sits above the current tangent.
        int nextPointIndex = leftChildHull.size() - 2;
        Point nextPoint = leftChildHull.get(nextPointIndex);
        while (crossProduct(leftUpperTangent, rightUpperTangent, nextPoint) > 0){
            
        }




    }

    /**
     * Computes the cross product of theree points.
     * Works by finding the cross product between vector ab and vector ac.
     * 
     * @param a the first point
     * @param b the second point
     * @param c the third point
     */
    public double crossProduct(Point a, Point b, Point c) {
        return (b.getX() - a.getX()) * (c.getY() - a.getY()) - (b.getY() - a.getY()) * (c.getX() - a.getX());
    }
}