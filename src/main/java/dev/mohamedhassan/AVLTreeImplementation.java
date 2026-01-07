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

        current.height = Math.max(height(current.right), height(current.left)) + 1;

        return balance(current);
    }

    private Node balance(Node current) {
        if(isLeftHeavy(current)){
            if(balanceFactor(current.left) < 0)
                current.left = leftRotate(current.left);
            return rightRotate(current);

        } else if (isRightHeavy(current)) {
            if(balanceFactor(current.right) > 0)
                current.right = rightRotate(current.right);
            return leftRotate(current);
        }

        return current;
    }

    private Node leftRotate(Node root)
    {
        var newRoot = root.right;
        root.right = newRoot.left;
        newRoot.left = root;

        setHeight(root);
        setHeight(newRoot);

        return newRoot;
    }

    private Node rightRotate(Node root)
    {
        var newRoot = root.left;
        root.left = newRoot.right;
        newRoot.right = root;

        setHeight(root);
        setHeight(newRoot);

        return newRoot;
    }

    private void setHeight(Node node)
    {
        node.height = Math.max(height(node.left), height(node.right)) + 1;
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
