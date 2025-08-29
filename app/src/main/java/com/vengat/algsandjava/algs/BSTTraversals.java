package com.vengat.algsandjava.algs;

import java.util.Stack;

public class BSTTraversals {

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

    static void preorder_traversal(BinaryTreeNode root) {
        // Write your code here.
        if (root == null) {
            return;
        }
        System.out.print(root.value + " ");
        preorder_traversal(root.left);
        preorder_traversal(root.right);
    }

    static void inorder_traversal(BinaryTreeNode root) {
        // Write your code here.
        if (root == null) {
            return;
        }
        inorder_traversal(root.left);
        System.out.print(root.value + " ");
        inorder_traversal(root.right);
    }

    static void postorder_traversal(BinaryTreeNode root) {
        // Write your code here.
        if (root == null) {
            return;
        }
        postorder_traversal(root.left);
        postorder_traversal(root.right);
        System.out.print(root.value + " ");
    }

    static void preorder_traversal_iterative(BinaryTreeNode root) {
        // Write your code here.
        Stack<BinaryTreeNode> stack = new Stack<>();
        stack.push(root);

        while (!stack.isEmpty()) {
            BinaryTreeNode node = stack.pop();
            System.out.print(node.value + " ");
            if (node.right != null) {
                stack.push(node.right);
            }
            if (node.left != null) {
                stack.push(node.left);
            }
        }
    }

    static void inorder_traversal_iterative(BinaryTreeNode root) {
        // Write your code here.
        Stack<BinaryTreeNode> stack = new Stack<>();
        BinaryTreeNode current = root;

        while (current != null || !stack.isEmpty()) {
            while (current != null) {
                stack.push(current);
                current = current.left;
            }
            current = stack.pop();
            System.out.print(current.value + " ");
            current = current.right;
        }
    }

    static void inorder_traversal_iterative2(BinaryTreeNode root) {

        Stack<BinaryTreeNode> stack = new Stack<>();
        BinaryTreeNode current = root;

        while (current != null || !stack.isEmpty()) {
            if (current != null) {
                stack.push(current);
                current = current.left;
            } else {
                current = stack.pop();
                System.out.println(current.value + " ");
                current = current.right;
            }
        }
    }

    static boolean isMirror(BinaryTreeNode root1, BinaryTreeNode root2) {
        if (root1 == null && root2 == null) {
            return true;
        }
        if (root1 == null || root2 == null) {
            return false;
        }

        return (root1.value == root2.value
                && isMirror(root1.left, root2.right)
                && isMirror(root1.right, root2.left));
    }

    static void postorder_traversal_iterative(BinaryTreeNode root) {
        // Write your code here.
        Stack<BinaryTreeNode> stack = new Stack<>();
        Stack<Integer> output = new Stack<>();
        stack.push(root);

        while (!stack.isEmpty()) {
            BinaryTreeNode node = stack.pop();
            output.push(node.value);
            if (node.left != null) {
                stack.push(node.left);
            }
            if (node.right != null) {
                stack.push(node.right);
            }
        }

        while (!output.isEmpty()) {
            System.out.print(output.pop() + " ");
        }
    }

    static BinaryTreeNode mirror(BinaryTreeNode root) {
        if (root == null) {
            return null;
        }

        BinaryTreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;

        mirror(root.left);
        mirror(root.right);

        return root;
    }

    static BinaryTreeNode mirror2(BinaryTreeNode root) {
        if (root == null) {
            return null;
        }

        BinaryTreeNode left = mirror(root.left);
        BinaryTreeNode right = mirror(root.right);
        root.left = right;
        root.right = left;
        return root;
    }

    static int height_of__binary_tree(BinaryTreeNode root) {
        if (root == null) {
            return 0;
        }

        return 1 + Math.max(height_of__binary_tree(root.left), height_of__binary_tree(root.right));
    }

    static int maximum_depth(BinaryTreeNode root) {
        if (root == null) {
            return 0;
        }

        int left = maximum_depth(root.left);
        int right = maximum_depth(root.right);

        return 1 + Math.max(left, right);
    }

    static boolean isSymmetric(BinaryTreeNode root) {
        return isMirror(root, root);
    }

    public static void main(String[] args) {
        BinaryTreeNode root = new BinaryTreeNode(1);
        root.left = new BinaryTreeNode(2);
        root.right = new BinaryTreeNode(3);
        root.left.left = new BinaryTreeNode(4);
        root.left.right = new BinaryTreeNode(5);
        root.right.left = new BinaryTreeNode(6);
        root.right.right = new BinaryTreeNode(7);
        System.out.println("Preorder Traversal:");
        preorder_traversal(root);
        System.out.println("\nInorder Traversal:");
        inorder_traversal(root);
        System.out.println("\nPostorder Traversal:");
        postorder_traversal(root);
    }
}
