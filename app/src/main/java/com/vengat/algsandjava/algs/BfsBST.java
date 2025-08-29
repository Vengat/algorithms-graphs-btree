package com.vengat.algsandjava.algs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class BfsBST {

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

    static ArrayList<ArrayList<Integer>> level_order_traversal(BinaryTreeNode root) {
        // Write your code here.
        ArrayList<ArrayList<Integer>> res = new ArrayList<>();
        traverse(root, res);
        return res;
    }

    static void traverse(BinaryTreeNode root, ArrayList<ArrayList<Integer>> res) {
        ArrayList<Integer> nodes = new ArrayList<>();
        LinkedList<BinaryTreeNode> que = new LinkedList<>();
        que.add(root);
        nodes.add(root.value);
        int i = 0;
        while (!que.isEmpty()) {
            if (que.size() == ((Math.pow(2, i)))) {
                i++;
                res.add(new ArrayList<>(nodes));

                nodes.clear();
            }
            BinaryTreeNode node = que.poll();

            if (node.left != null) {
                que.add(node.left);
                nodes.add(node.left.value);
            }

            if (node.right != null) {
                que.add(node.right);
                nodes.add(node.right.value);
            }
        }
    }

    static void traverse_auto(BinaryTreeNode root, ArrayList<ArrayList<Integer>> res) {
        if (root == null)
            return; // Handle null root

        Queue<BinaryTreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            ArrayList<Integer> currentLevel = new ArrayList<>();

            for (int i = 0; i < levelSize; i++) {
                BinaryTreeNode node = queue.poll();
                currentLevel.add(node.value);

                if (node.left != null)
                    queue.offer(node.left);
                if (node.right != null)
                    queue.offer(node.right);
            }

            res.add(currentLevel);
        }
    }

    public void levelOrderTraversal(BinaryTreeNode root) {
        if (root == null)
            return;
        Queue<BinaryTreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            BinaryTreeNode node = queue.poll();
            System.out.print(node.value + " ");
            if (node.left != null)
                queue.offer(node.left);
            if (node.right != null)
                queue.offer(node.right);
        }
    }

    public BinaryTreeNode delete_node_with_successor(BinaryTreeNode root, Integer key) {
        if (root == null)
            return root;
        if (key < root.value) {
            root.left = delete_node_with_successor(root.left, key);
        } else if (key > root.value) {
            root.right = delete_node_with_successor(root.right, key);
        } else {
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            }
            // root.value = minValue(root.right);
            // root.right = delete_node_with_successor(root.right, root.value);
            BinaryTreeNode successor = root.right;
            BinaryTreeNode parent = null;
            while (successor.left != null) {
                parent = successor;
                successor = successor.left;
            }
            root.value = successor.value;
            if (parent != null) {
                parent.left = successor.right;
            } else {
                root.right = successor.right;
            }
        }
        return root;
    }

    private Integer minValue(BinaryTreeNode root) {
        Integer min = root.value;
        while (root.left != null) {
            min = root.left.value;
            root = root.left;
        }
        return min;
    }

    static int diameter_of_tree(BinaryTreeNode root) {
        // Write your code here.
        if (root == null)
            return 0;
        int left_height = height(root.left);
        int right_height = height(root.right);
        int left_diameter = diameter_of_tree(root.left);
        int right_diameter = diameter_of_tree(root.right);
        return Math.max(left_height + right_height + 1, Math.max(left_diameter, right_diameter));
    }

    static int height(BinaryTreeNode root) {
        if (root == null)
            return 0;
        return 1 + Math.max(height(root.left), height(root.right));
    }

    public BinaryTreeNode longest_common_ancestor(BinaryTreeNode root, Integer p, Integer q) {
        if (root == null)
            return null;
        if (root.value == p || root.value == q)
            return root;
        BinaryTreeNode left = longest_common_ancestor(root.left, p, q);
        BinaryTreeNode right = longest_common_ancestor(root.right, p, q);
        if (left != null && right != null)
            return root;
        return left != null ? left : right;
    }

    public static void main(String[] args) {
        BfsBST bfsBST = new BfsBST();
        BinaryTreeNode root = bfsBST.new BinaryTreeNode(1);
        root.left = bfsBST.new BinaryTreeNode(2);
        root.right = bfsBST.new BinaryTreeNode(3);
        root.left.left = bfsBST.new BinaryTreeNode(4);
        root.left.right = bfsBST.new BinaryTreeNode(5);
        root.right.left = bfsBST.new BinaryTreeNode(6);
        root.right.right = bfsBST.new BinaryTreeNode(7);
        ArrayList<ArrayList<Integer>> res = level_order_traversal(root);
        for (ArrayList<Integer> list : res) {
            for (Integer val : list) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }

}
