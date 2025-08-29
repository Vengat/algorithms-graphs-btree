package com.vengat.algsandjava.algs;

import java.util.ArrayList;

public class LinkedList {

    private class Node {
        int value;
        Node next;

        public Node(int value) {
            this.value = value;
            this.next = null;
        }
    }

    private ArrayList<Integer> list;
    private int size;
    private Node head;
    private Node tail;

    public LinkedList() {
        list = new ArrayList<>();
        size = 0;
        head = null;
        tail = null;
    }

    public void add(int value) {
        Node node = new Node(value);
        if (head == null) {
            head = node;
            tail = node;
        } else {
            tail.next = node;
            tail = node;
        }
        size++;
    }

    public void remove(int value) {
        Node current = head;
        Node previous = null;
        while (current != null) {
            if (current.value == value) {
                if (previous == null) {
                    head = current.next;
                } else {
                    previous.next = current.next;
                }
                size--;
                return;
            }
            previous = current;
            current = current.next;
        }
    }

    public int size() {
        return size;
    }

    public boolean contains(int value) {
        Node current = head;
        while (current != null) {
            if (current.value == value) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public ArrayList<Integer> toList() {
        Node current = head;
        while (current != null) {
            list.add(current.value);
            current = current.next;
        }
        return list;
    }

    public static void main(String[] args) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(1);
        linkedList.add(2);
        linkedList.add(3);
        linkedList.add(4);
        linkedList.add(5);
        linkedList.add(6);
        linkedList.add(7);
        linkedList.add(8);
        linkedList.add(9);
        linkedList.add(10);
        linkedList.remove(5);
        System.out.println(linkedList.size());
        System.out.println(linkedList.contains(5));
        System.out.println(linkedList.toList());
    }
}
