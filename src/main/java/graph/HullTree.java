package graph;

import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

public class HullTree {
    private HullNode root;

    /**
     * Constructor for a hull tree.
     */
    public HullTree() {
        root = new HullNode(null, null, null);
    }

    /**
     * Returns a deep copy of a hull tree.
     */
    public HullTree copyHullTree() {
        HullTree newHullTree = new HullTree();
        newHullTree.setRoot(copyNodes(null, root));
        return newHullTree;
    }

    /**
     * Helper method for copyHullTree that copies nodes.
     * 
     * @param parentCopyNode the parent of the copy node
     * @param originalNode the original node to be copied
     */
    public HullNode copyNodes(HullNode parentCopyNode, HullNode originalNode) {
        // Create a new copy of the node
        HullNode copyNode = new HullNode(null, null, null);
        // Copy the list of points
        List<Point> copyHull = copyNode.getHull();
        List<Point> originalHull = originalNode.getHull();
        for (Point originalPoint : originalHull) {
            copyHull.add(new Point(originalPoint));
        }
        copyNode.setHull(copyHull);
        //Copy the parent relationship
        copyNode.setParent(parentCopyNode);
        //Copy the left and right child relationship
        HullNode leftNode = null;
        HullNode rightNode = null;
        if (originalNode.getLeftChild() != null) {
            leftNode = copyNodes(copyNode, originalNode.getLeftChild());
        }
        if (originalNode.getRightChild() != null) {
            rightNode = copyNodes(copyNode, originalNode.getRightChild());
        }
        copyNode.setLeftChild(leftNode);
        copyNode.setRightChild(rightNode);
        return copyNode;
    }

    public HullNode getRoot() {
        return root;
    }

    public void setRoot(HullNode root) {
        this.root = root;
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
            // Check if the cross product between the first point of the left hull, the first point of the right hull, and any other point is always 0
            boolean sameLine = true;
            for (int i = 1; i < leftHull.size(); i++) {
                if (crossProduct(leftHull.get(0), rightHull.get(0), leftHull.get(i)) != 0) {
                    sameLine = false;
                }
            }
            for (int j = 1; j< rightHull.size(); j++) {
                if (crossProduct(leftHull.get(0), rightHull.get(0), rightHull.get(j)) != 0) {
                    sameLine = false;
                }
            }
            // If the points were all on the same line, the new hull is just the two endpoints
            if (sameLine) {
                newHull.add(leftHull.get(0));
                newHull.add(rightHull.get(rightHull.size() - 1));
                return newHull;
            }
        }
        //Proceed with the merge as normal
        // Find the index of the rightmost point on the left hull and the leftmost point on the right hull.
        int rightmostPointIndex = 0;
        int leftmostPointIndex = 0;
        for (int i = 1; i < leftHull.size(); i++) {
            if (leftHull.get(i).getX() > leftHull.get(rightmostPointIndex).getX()) {
                rightmostPointIndex = i;
            }
        }
        for (int i = 1; i < rightHull.size(); i++) {
            if (rightHull.get(i).getX() < rightHull.get(leftmostPointIndex).getX()) {
                leftmostPointIndex = i;
            }
        }
        // Create an upper and lower tangent
        int leftUpperTangentIndex = rightmostPointIndex;
        int leftLowerTangentIndex = rightmostPointIndex;
        Point leftUpperTangent = leftHull.get(leftUpperTangentIndex);
        Point leftLowerTangent = leftHull.get(leftLowerTangentIndex);
        int rightUpperTangentIndex = leftmostPointIndex;
        int rightLowerTangentIndex = leftmostPointIndex;
        Point rightUpperTangent = rightHull.get(rightUpperTangentIndex);
        Point rightLowerTangent = rightHull.get(rightLowerTangentIndex);
        // For the upper tangent
        Point nextPoint;
        int nextLeftIndex = leftUpperTangentIndex + 1;
        int nextRightIndex = rightUpperTangentIndex - 1;
        while(true) {
            if (nextLeftIndex == leftHull.size()) {
                nextLeftIndex = 0;
            }
            if (nextRightIndex == -1) {
                nextRightIndex = rightHull.size() - 1;
            }
            // Keep moving the left point counter-clockwise as long as it sits above the current tangent.
            nextPoint = leftHull.get(nextLeftIndex);
            if (crossProduct(leftUpperTangent, rightUpperTangent, nextPoint) > 0) {
                leftUpperTangent = nextPoint;
                leftUpperTangentIndex = nextLeftIndex;
                nextLeftIndex++;
                continue;
            }
            nextPoint = rightHull.get(nextRightIndex);
            if (crossProduct(leftUpperTangent, rightUpperTangent, nextPoint) > 0) {
                rightUpperTangent = nextPoint;
                rightUpperTangentIndex = nextRightIndex;
                nextRightIndex--;
                continue;
            }
            break;
        }
        // For the lower tangent
        // Keep moving the left point clockwise as long as it sits below the current tangent.
        // Keep moving the right point counter-clockwise as long as it sits below the current tangent.
        nextLeftIndex = leftLowerTangentIndex - 1;
        nextRightIndex = rightLowerTangentIndex + 1;
        while(true) {
            if (nextLeftIndex == -1) {
                nextLeftIndex = leftHull.size() - 1;
            }
            if (nextRightIndex == rightHull.size()) {
                nextRightIndex = 0;
            }
            // Keep moving the left point counter-clockwise as long as it sits above the current tangent.
            nextPoint = leftHull.get(nextLeftIndex);
            if (crossProduct(leftLowerTangent, rightLowerTangent, nextPoint) < 0) {
                leftLowerTangent = nextPoint;
                leftLowerTangentIndex = nextLeftIndex;
                nextLeftIndex--;
                continue;
            }
            nextPoint = rightHull.get(nextRightIndex);
            if (crossProduct(leftLowerTangent, rightLowerTangent, nextPoint) < 0) {
                rightLowerTangent = nextPoint;
                rightLowerTangentIndex = nextRightIndex;
                nextRightIndex++;
                continue;
            }
            break;
        }
        // Construct the merged hull, which are the points of the left hull from the left upper tangent point to the left lower tangent point, counter-clockwise,
        // and the points of the right hull from the lower right tangent point to the upper right tangentpoint, counter-clockwise
        int curIndex = leftUpperTangentIndex;
        while (curIndex != leftLowerTangentIndex) {
            newHull.add(leftHull.get(curIndex));
            curIndex++;
            curIndex = curIndex % leftHull.size();
        }
        newHull.add(leftHull.get(leftLowerTangentIndex));
        curIndex = rightLowerTangentIndex;
        while (curIndex != rightUpperTangentIndex) {
            newHull.add(rightHull.get(curIndex));
            curIndex++;
            curIndex = curIndex % rightHull.size();
        }
        newHull.add(rightHull.get(rightUpperTangentIndex));
        // Get rid of any points which are collinear in the new hull
        for (int i = 0; i < newHull.size(); i++) {
            // Stop runnning collinearity check if there are only two or fewer points
            if (newHull.size() <= 2) {
                break;
            }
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
        }
        return newHull;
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

    /**
     * Recomputes the hulls of all nodes that contained the point.
     * 
     * @param point the point
     */
    public void recomputeHulls(Point point) {
        // Find the leaf node associated with the point and delete it
        HullNode leaf = findLeaf(root, point);
        if (leaf == null) {
            return;
        }
        leaf.setHull(new ArrayList<>());
        // Remerge every hull that used the associated point
        HullNode parent = leaf.getParent();
        while (parent != null) {
            List<Point> newHull = merge(parent.getLeftChild().getHull(), parent.getRightChild().getHull());
            parent.setHull(newHull);
            parent = parent.getParent();
        }
    }

    /**
     * Helper method for recompute hulls that finds a leaf node.
     * 
     * @param node the starting node
     * @param point the point the leaf node contains
     * @return the associated leaf node
     */
    public HullNode findLeaf(HullNode node, Point point) {
        // If on a leaf node, check if it contains the correct point
        if (node.getLeftChild() == null && node.getRightChild() == null) {
            if (node.getHull().isEmpty()) {
                return null;
            }
            else if (point.getX() == node.getHull().get(0).getX() && point.getY() == node.getHull().get(0).getY()) {
                return node;
            }
            else {
                return null;
            }
        }
        //Recursively call on left and right child nodes
        HullNode result = null;
        if (node.getLeftChild() != null) {
            result = findLeaf(node.getLeftChild(), point);
            if (result != null) {
                return result;
            }
        }
        if (node.getRightChild() != null) {
            result = findLeaf(node.getRightChild(), point);
            if (result != null) {
                return result;
            }
        }
        return result;
    }
}