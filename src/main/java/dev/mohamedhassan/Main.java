package dev.mohamedhassan;

public class Main {
    public static void main(String[] args) {

        Main.chapterBinaryTree();
    }

    public static void chapterBinaryTree()
    {
        var tree = new BinaryTreeImplementation();
        var values = new int[]{7, 4, 9, 1, 6, 8, 10};
        for (var v: values) tree.insert(v);

        System.out.println(tree.minBinarySearchTree());
    }
}