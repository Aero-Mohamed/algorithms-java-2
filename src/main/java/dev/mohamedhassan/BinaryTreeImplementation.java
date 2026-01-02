package dev.mohamedhassan;

import javax.crypto.spec.PSource;
import java.util.ArrayList;

public class BinaryTreeImplementation {

    public Node getRoot() {
        return root;
    }

    public class Node {
        private int value;
        private Node left;
        private Node right;

        public Node(int value) {
            this.value = value;
        }

        @Override
        public String toString() {
            return "Node="+value;
        }
    }

    private Node root;

    public void insert(int value)
    {
        var node = new Node(value);

        if(root == null){
            root = node;
            return;
        }

        var current = root;
        while(true) {
            if(value > current.value) {
                if (current.right == null) {
                    current.right = node;
                    return;
                }
                current = current.right;
            } else {
                if(current.left == null) {
                    current.left = node;
                    return;
                }
                current = current.left;
            }
        }

    }

    public boolean find(int value)
    {
        var current = root;

        while(current != null) {
            if(value == current.value) return true;

            if(value > current.value) current = current.right;
            else current = current.left;
        }

        return false;
    }

    public void swapRoot()
    {
        var left = root.left;
        root.left = root.right;
        root.right = left;
    }

    public void traverseLevelOrder()
    {
        for(int i =0; i <= height(); i++){
            getNodesAtDistanceNode(i).forEach(System.out::println);
            System.out.println("---");
        }
    }

    public ArrayList<Node> getNodesAtDistanceNode(int k)
    {
        var list = new ArrayList<Node>();
        getNodesAtDistanceNode(root, k, list);
        return list;
    }

    private void getNodesAtDistanceNode(Node rt, int k, ArrayList<Node> list)
    {
        if(rt == null) return;
        if(k == 0) {
            list.add(rt);
            return;
        }

        getNodesAtDistanceNode(rt.left, k-1, list);
        getNodesAtDistanceNode(rt.right, k-1, list);
    }

    public boolean isValid() { return isValid(root); }

    private boolean isValid(Node rt)
    {
        if(rt == null) return true;

        boolean isValid = true;

        if(rt.left != null) isValid = rt.left.value < rt.value;
        if(rt.right != null) isValid = isValid && rt.right.value > rt.value;

        return isValid && isValid(rt.left) && isValid(rt.right);
    }

    public boolean isEqual(BinaryTreeImplementation tree) {
        if(tree == null) return false;

        return isEqual(root, tree.root);
    }

    private boolean isEqual(Node rt1, Node rt2)
    {
        boolean areEqual = rt1.value == rt2.value;

        if(rt1.left != null) areEqual = areEqual && isEqual(rt1.left, rt2.left);
        if(rt1.right != null) areEqual = areEqual && isEqual(rt1.right, rt2.right);

        return areEqual;
    }

    public int minBinarySearchTree()
    {
        if(root == null) throw new IllegalStateException("Empty Tree");

        var current = root;
        while (current.left != null) {
            current = current.left;
        }

        return current.value;
    }

    public int minBinaryTree(){ return minBinaryTree(root); }

    private int minBinaryTree(Node rt)
    {
        if(rt == null) throw new IllegalStateException("Empty Tree");

        int minValue = rt.value;
        if(rt.left != null) minValue = Math.min(minBinaryTree(rt.left), minValue);
        if(rt.right != null) minValue = Math.min(minBinaryTree(rt.right), minValue);

        return minValue;
    }

    public int height()
    {
        return height(root);
    }

    private int height(Node rt)
    {
        if(rt == null || (rt.left == null && rt.right == null) ) return 0;

        return 1 + Math.max(height(rt.left), height(rt.right));
    }

    public void traversePreOrder(){
        traversePreOrder(root);
    }

    private void traversePreOrder(Node rt)
    {
        if(rt == null) return;

        System.out.println(rt.value);
        traversePreOrder(rt.left);
        traversePreOrder(rt.right);
    }

    public void traverseInOrder(){
        traverseInOrder(root);
    }

    private void traverseInOrder(Node rt)
    {
        if(rt == null) return;

        traverseInOrder(rt.left);
        System.out.println(rt.value);
        traverseInOrder(rt.right);
    }

    public void traversePostOrder()
    {
        traversePostOrder(root);
    }

    private void traversePostOrder(Node rt)
    {
        if(rt == null) return;

        traversePostOrder(rt.left);
        traversePostOrder(rt.right);
        System.out.println(rt.value);
    }
}
