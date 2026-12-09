package graph;

import java.awt.Point;
import java.util.ArrayList;
import java.util.List;

public class HullNode {
    private HullNode parent;
    private HullNode leftChild;
    private HullNode rightChild;
    private List<Point> hull;

    /**
     * Constructor for a hull node.
     * 
     * @param parent the parent node
     * @param leftChild the left child node
     * @param rightChild the right child node
     */
    public HullNode(HullNode parent, HullNode leftChild, HullNode rightChild) {
        this.parent = parent;
        this.leftChild = leftChild;
        this.rightChild = rightChild;
        hull = new ArrayList<>();
    }

    public HullNode getLeftChild() {
        return this.leftChild;
    }

    public HullNode getRightChild() {
        return this.rightChild;
    }

    public HullNode getParent() {
        return this.parent;
    }

    public List<Point> getHull() {
        return this.hull;
    }

    public void setLeftChild(HullNode node) {
        leftChild = node;
    }

    public void setRightChild(HullNode node) {
        rightChild = node;
    }

    public void setParent(HullNode node) {
        parent = node;
    }

    public void setHull(List<Point> newHull) {
        hull = newHull;
    }
}