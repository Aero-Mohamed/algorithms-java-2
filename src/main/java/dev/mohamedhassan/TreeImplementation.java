package dev.mohamedhassan;

public class TreeImplementation {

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
