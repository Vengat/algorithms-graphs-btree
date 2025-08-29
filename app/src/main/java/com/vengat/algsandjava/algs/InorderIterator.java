package com.vengat.algsandjava.algs;

import java.util.NoSuchElementException;
import java.util.Stack;

public class InorderIterator {

    private static class BinaryTreeNode {
        int value;
        BinaryTreeNode left;
        BinaryTreeNode right;

        public BinaryTreeNode(int value) {
            this.value = value;
        }
    }

    private BinaryTreeNode root;
    private Stack<BinaryTreeNode> stack;

    public InorderIterator(BinaryTreeNode root) {
        this.root = root;
        stack = new Stack<>();

        if (root != null) {
            stack.push(root);
            if (root.left != null) {
                stack.push(root.left);
            }
        }
    }

    public void add(BinaryTreeNode node) {
        if (node != null) {
            stack.push(node);
            if (node.left != null) {
                stack.push(node.left);
            }
        }
    }

    public boolean hasNext() {
        return !stack.isEmpty();
    }

    public int nextValue() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more elements in the iterator.");
        }

        BinaryTreeNode node = stack.pop();
        if (node.right != null) {
            stack.push(node.right);
            if (node.right.left != null) {
                stack.push(node.right.left);
            }
        }

        return node.value;
    }

    public static void main(String[] args) {
        BinaryTreeNode root = new BinaryTreeNode(1);
        root.left = new BinaryTreeNode(2);
        root.right = new BinaryTreeNode(3);
        root.left.left = new BinaryTreeNode(4);
        root.left.right = new BinaryTreeNode(5);
        root.right.left = new BinaryTreeNode(6);
        root.right.right = new BinaryTreeNode(7);
        InorderIterator iterator = new InorderIterator(root);
        while (iterator.hasNext()) {
            System.out.println(iterator.nextValue());
        }
    }
}
