package com.vengat.algsandjava.algs;

import java.util.ArrayList;

public class DoublyLinkedList {

    private class Node {
        int value;
        Node next;
        Node prev;

        public Node(int value) {
            this.value = value;
            this.next = null;
            this.prev = null;
        }
    }

    private ArrayList<Integer> list;
    private int size;
    private Node head;
    private Node tail;

}
