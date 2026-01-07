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

        if(current.value > value){
            current.left = insert(current.left, value);
        }else{
            current.right = insert(current.right, value);
        }

        return current;
    }

}
