package com.vengat.algsandjava.algs;

import java.util.ArrayList;

public class DeleteBST {
    
    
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
    
 
 
    static BinaryTreeNode delete_from_bst(BinaryTreeNode root, ArrayList<Integer> values_to_be_deleted) {
        // Write your code here.
        for(Integer value : values_to_be_deleted) {
            BinaryTreeNode node_to_delete = get_node_to_delete(root, value);
            root = delete_node_rec(root, node_to_delete, value);
        }
        return root;
    }
    

    
    static BinaryTreeNode delete_node_rec(BinaryTreeNode root, BinaryTreeNode node_to_delete, Integer val) {
        
        if (node_to_delete == null) return root;
        
        BinaryTreeNode successor = null;
        BinaryTreeNode parent = null;
        BinaryTreeNode current = null;
        
        if (node_to_delete.right != null && node_to_delete.left != null) {
            successor = node_to_delete.right;
            while (successor.left != null) {
                parent = successor;
                successor = successor.left;
            }
            
            node_to_delete.value = successor.value;
            
            parent = removeFromParent(parent, successor);
        } else if (node_to_delete.left != null && node_to_delete.right == null){
            successor = node_to_delete.left;
            while (successor.right != null) {
                parent = successor;
                successor = successor.right;
            }
            
            node_to_delete.value = successor.value;
            parent = removeFromParent(parent, successor);
        } else if (node_to_delete.left == null && node_to_delete.right != null) {
            successor = node_to_delete.right;
            while (successor.left != null) {
                parent = successor;
                successor = successor.left;
            }
            
            node_to_delete.value = successor.value;
            parent = removeFromParent(parent, successor);
        } else {
            current = root;
            while (current != null) {
                parent = current;
                if (current.value.equals(val)) {
                    break;
                } else if (val < current.value) {
                    current = current.left;
                } else {
                    current = current.right;
                }
            }

            if (current == null) return root;
            if(root.value.equals(current.value)) {
                root = null;
                return root;
            }
            parent = removeFromParent(parent, current);
            
        }
        
        return root;
    }
    
    static BinaryTreeNode get_node_to_delete(BinaryTreeNode root, Integer val) {
        
        if (root == null) return null;
        
        if (root.value.equals(val)) {
            return root;
        } else if (val < root.value) {
            return get_node_to_delete(root.left, val);
        } else if (val > root.value) {
            return get_node_to_delete(root.right, val);
        }
        return root;
    }

    static BinaryTreeNode removeFromParent(BinaryTreeNode parent, BinaryTreeNode node) {
        if (parent == null) return null;
        if (parent.left != null && parent.left.value.equals(node.value)) {
            parent.left = null;
        } else if (parent.right != null && parent.right.value.equals(node.value)) {
            parent.right = null;
        }
        return parent;
    }
}
