package com.vengat.algsandjava.algs;

import java.util.ArrayList;

import com.vengat.algsandjava.algs.SearchBST.BinaryTreeNode;

public class BuildBST {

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

    static BinaryTreeNode build_a_bst(ArrayList<Integer> values) {
        // Write your code here.
        BinaryTreeNode root = build(null, values);
        return root;
    }

    static BinaryTreeNode build(BinaryTreeNode root, ArrayList<Integer> values) {
        Integer k = values.get(values.size() - 1);
        values.remove(values.size() - 1);

        if (root == null) {
            return new BinaryTreeNode(k);
        }

        if (k < root.value) {
            root.left = build(root.left, values);
        } else if (k > root.value) {
            root.right = build(root.right, values);
        }

        return root;
    }

    // build mirror image of the tree
    static BinaryTreeNode build_mirror(BinaryTreeNode root) {
        // Write your code here.
        if (root == null) {
            return null;
        }
        BinaryTreeNode left = build_mirror(root.left);
        BinaryTreeNode right = build_mirror(root.right);
        root.left = right;
        root.right = left;
        return root;
    }

}
