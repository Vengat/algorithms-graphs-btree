package com.vengat.algsandjava.algs;

import java.util.ArrayList;

public class PrintAllPathsTree {

    static class BinaryTreeNode {
        Integer value;
        BinaryTreeNode left;
        BinaryTreeNode right;

        BinaryTreeNode(Integer value) {
            this.value = value;
            this.left = null;
            this.right = null;
        }
    }

    /*
     * For your reference:
     * class BinaryTreeNode {
     * Integer value;
     * BinaryTreeNode left;
     * BinaryTreeNode right;
     * 
     * BinaryTreeNode(Integer value) {
     * this.value = value;
     * this.left = null;
     * this.right = null;
     * }
     * }
     */
    static ArrayList<ArrayList<Integer>> all_paths_of_a_binary_tree(BinaryTreeNode root) {
        // Write your code here.
        ArrayList<ArrayList<Integer>> paths = new ArrayList<>();
        ArrayList<Integer> res = new ArrayList<>();
        paths_tree(root, paths, res);
        return paths;
    }

    static void paths_tree(BinaryTreeNode root, ArrayList<ArrayList<Integer>> paths, ArrayList<Integer> res) {

        if (root == null) {
            return;
        }

        res.add(root.value);

        if (root.left == null && root.right == null) {
            paths.add(new ArrayList<>(res));
        } else {

            paths_tree(root.left, paths, res);

            paths_tree(root.right, paths, res);
        }

        res.remove(res.size() - 1);

    }
}
