package com.vengat.algsandjava.algs;
import java.util.ArrayList;

public class PreorderTraversal {
    
    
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
    
    static ArrayList<Integer> preorder(BinaryTreeNode root) {
        // Write your code here.
        ArrayList<Integer> res = new ArrayList<>();
        preorder_helper(root, res);
        return res;
    }
    
    static void preorder_helper(BinaryTreeNode root, ArrayList<Integer> res) {
        if (root == null) return;
        
        res.add(root.value);
        
        preorder_helper(root.left, res);
        preorder_helper(root.right, res);
    }

}
