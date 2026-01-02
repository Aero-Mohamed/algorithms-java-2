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

        var tree2 = new BinaryTreeImplementation();
        var values2 = new int[]{7, 4, 1, 9, 10, 8, 6};
        for (var v: values2) tree2.insert(v);

        tree.swapRoot();
        System.out.println(tree.isValid());
    }
}