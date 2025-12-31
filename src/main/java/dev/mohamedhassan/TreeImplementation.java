package dev.mohamedhassan;

public class TreeImplementation {

    private class Node {
        private int value;
        private Node left;
        private Node right;

        public Node(int value) {
            this.value = value;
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

}
