package dev.mohamedhassan;

public class AVLTreeImplementation {

    private Node root;
    public Node getRoot() {
        return root;
    }

    public class Node {
        private int value;
        private Node left;
        private Node right;
        private int height;
        private int balanceFactor;

        public Node(int value) {
            this.value = value;
        }

        @Override
        public String toString() {
            return "Node="+value;
        }
    }

    public void insert(int value) {
        root = insert(root, value);
    }

    private Node insert(Node current, int value) {
        if(current == null) return new Node(value);

        if(current.value > value)
            current.left = insert(current.left, value);
        else
            current.right = insert(current.right, value);

        current.height = Math.max(height(current.right), height(current.right)) + 1;
        current.balanceFactor = balanceFactor(current);

        if(isLeftHeavy(current))
            System.out.println(current.value + " is left heavy");
        else if (isRightHeavy(current))
            System.out.println(current.value + " is right heavy");

        return current;
    }

    private int height(Node node)
    {
        if(node == null) return -1;
        return node.height;
    }

    private boolean isLeftHeavy(Node node) {
        return balanceFactor(node) > 1;
    }

    private boolean isRightHeavy(Node node) {
        return balanceFactor(node) < -1;
    }

    private int balanceFactor(Node node) {
        return node == null ? 0: height(node.left) - height(node.right);
    }

}
