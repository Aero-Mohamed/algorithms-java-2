package dev.mohamedhassan;

public class Main {
    public static void main(String[] args) {

        // Main.chapterBinaryTree();
        Main.chapterAvlTree();
    }

    /**
     * Chapter 2: AVL Tree
     */
    public static void chapterAvlTree()
    {
        var tree = new AVLTreeImplementation();
        var values = new int[]{7, 4, 9, 1, 6, 8, 10};
        for (var v: values) tree.insert(v);
        System.out.println(tree.getRoot());
    }

    /**
     * Chapter 1: Binary Search Tree
     */
    public static void chapterBinaryTree()
    {
        var tree = new BinaryTreeImplementation();
        var values = new int[]{7, 4, 9, 1, 6, 8, 10};
        for (var v: values) tree.insert(v);

        var tree2 = new BinaryTreeImplementation();
        var values2 = new int[]{7, 4, 1, 9, 10, 8, 6};
        for (var v: values2) tree2.insert(v);

        tree.traverseLevelOrder();
    }
}