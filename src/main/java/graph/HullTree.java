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

    /**
     * Merges the hulls in the tree.
     * Call only after buildTree has been called.
     */
    public void mergeHulls () {
        mergeHull(root);
    }

    /**
     * Helper method for mergeHulls.
     * Merges the hulls at and below the current node.
     * 
     * @param node the current node
     */
    public void mergeHull(HullNode node) {
        HullNode leftChild = node.getLeftChild();
        HullNode rightChild = node.getRightChild();
        // Stop recursively calling once a leaf node is reached
        if (leftChild == null || rightChild == null) {
            return;
        }
        // If children nodes haven't got their merged hulls yet, recursively call on them
        if (leftChild.getHull().isEmpty()) {
            mergeHull(leftChild);
        }
        if (rightChild.getHull().isEmpty()) {
            mergeHull(rightChild);
        }
        // Get the new merged hull
        List<Point> newHull = merge(leftChild.getHull(), rightChild.getHull());
        node.setHull(newHull);
    }

    /**
     * Merges two hulls together.
     * 
     * @param leftHull the hull on the left
     * @param rightHull the hull on the right
     * @return the new merged hull
     */
    public List<Point> merge (List<Point> leftHull, List<Point> rightHull) {
        List<Point> newHull = new ArrayList<>();
        // Check if either hull is empty
        if (leftHull.isEmpty()) {
            return new ArrayList<>(rightHull);
        }
        if (rightHull.isEmpty()) {
            return new ArrayList<>(leftHull);
        }
        // If neither hull contains more than 2 points, check if they lie on the same line. If they do, the new hull is just the two end points of the line
        if (leftHull.size() <= 2 && rightHull.size() <= 2) {
            // Check if the slope of every possible pairing of points is the same
            boolean sameSlope = true;
            double slope = (rightHull.get(0).getY() - leftHull.get(0).getY()) / (rightHull.get(0).getX() - leftHull.get(0).getX());
            double curSlope;
            for (int i = 0; i < leftHull.size(); i++) {
                for (int j = 0; j < rightHull.size(); j++) {
                    if (i != 0 && j != 0) {
                        curSlope = (rightHull.get(j).getY() - leftHull.get(i).getY()) / (rightHull.get(j).getX() - leftHull.get(i).getX());
                        if (slope != curSlope) {
                            sameSlope = false;
                        }
                    }        
                }
            }
            // If the points were all on the same line, the new hull is just the two endpoints
            if (sameSlope) {
                newHull.add(leftHull.get(0));
                newHull.add(rightHull.get(rightHull.size() - 1));
                return newHull;
            }
        }
        //Proceed with the merge as normal
        // Create an upper and lower tangent
        int leftUpperTangentIndex = leftHull.size() - 1;
        int leftLowerTangentIndex = leftHull.size() - 1;
        Point leftUpperTangent = leftHull.get(leftUpperTangentIndex);
        Point leftLowerTangent = leftHull.get(leftLowerTangentIndex);
        int rightUpperTangentIndex = 0;
        int rightLowerTangentIndex = 0;
        Point rightUpperTangent = rightHull.get(rightUpperTangentIndex);
        Point rightLowerTangent = rightHull.get(rightLowerTangentIndex);
        // For the upper tangent
        // Keep moving the left point counter-clockwise as long as it sits above the current tangent.
        Point nextPoint;
        for (int i = 0; i < leftHull.size() - 1; i++) {
            nextPoint = leftHull.get(i);
            if (crossProduct(leftUpperTangent, rightUpperTangent, nextPoint) > 0) {
                leftUpperTangent = nextPoint;
                leftUpperTangentIndex = i;
            }
            else {
                break;
            }
        }
        // Keep moving the right point clockwise as long as it sits above the current tangent.
        for (int i = rightHull.size() - 1; i > 0; i--) {
            nextPoint = rightHull.get(i);
            if (crossProduct(leftUpperTangent, rightUpperTangent, nextPoint) > 0) {
                rightUpperTangent = nextPoint;
                rightUpperTangentIndex = i;
            }
            else {
                break;
            }
        }
        // For the lower tangent
        // Keep moving the left point clockwise as long as it sits below the current tangent.
        for (int i = leftHull.size() - 2; i >= 0; i--) {
            nextPoint = leftHull.get(i);
            if (crossProduct(leftLowerTangent, rightLowerTangent, nextPoint) < 0) {
                leftLowerTangent = nextPoint;
                leftLowerTangentIndex = i;
            }
            else {
                break;
            }
        }
        // Keep moving the right point counter-clockwise as long as it sits below the current tangent.
        for (int i = 1; i < rightHull.size(); i++) {
            nextPoint = rightHull.get(i);
            if (crossProduct(leftLowerTangent, rightLowerTangent, nextPoint) < 0) {
                rightLowerTangent = nextPoint;
                rightLowerTangentIndex = i;
            }
            else {
                break;
            }
        }
        // Construct the merged hull, which are the points of the left hull from the left upper tangent point to the left lower tangent point, counter-clockwise,
        // and the points of the right hull from the lower right tangent point to the upper right tangentpoint, counter-clockwise
        for (int i = leftUpperTangentIndex; i <= leftLowerTangentIndex; i++) {
            newHull.add(leftHull.get(i));
        }
        for (int i = rightLowerTangentIndex + 1; i < rightUpperTangentIndex; i++) {
            newHull.add(rightHull.get(i));
        }
        // Get rid of any points which are collinear in the new hull
        for (int i = 0; i < newHull.size(); i++) {
            // Get the index of the previous and next points
            int prevIndex = i - 1;
            int nextIndex = i + 1;
            if (prevIndex == - 1) {
                prevIndex = newHull.size() - 1;
            }
            if (nextIndex == newHull.size()) {
                nextIndex = 0;
            }
            // Check if the point is collinear with its neighbors, if so remove it
            if (crossProduct(newHull.get(prevIndex), newHull.get(i), newHull.get(nextIndex)) == 0) {
                newHull.remove(i);
                i--;
            }
        return newHull;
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