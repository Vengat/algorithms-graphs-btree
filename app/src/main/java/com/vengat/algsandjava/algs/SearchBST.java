package com.vengat.algsandjava.algs;

public class SearchBST {

    class BinaryTreeNode {
        Integer value;
        BinaryTreeNode left;
        BinaryTreeNode right;

        BinaryTreeNode(Integer value) {
            this.value = value;
            this.left = null;
            this.right = null;
        }
    }
    
    static Boolean search_node_in_bst(BinaryTreeNode root, Integer value) {
        // Write your code here.
        while (root != null) {
            if (root.value == value) {
                return true;
            } else if (root.value < value) {
                root = root.right;
            } else {
                root = root.left;
            }
        }
        return false;
    }

}
