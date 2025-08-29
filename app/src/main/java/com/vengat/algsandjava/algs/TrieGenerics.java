package com.vengat.algsandjava.algs;

public class TrieGenerics<V> {

    private static final int R = 256;
    private Node root = new Node();

    private static class Node<V> {
        private V value;
        private boolean isWord;
        private Node<V>[] next = new Node[R];
    }

    public void put(String key, V value) {
        root = put(root, key, value, 0);
    }

    private Node<V> put(Node<V> x, String key, V value, int d) {
        if (x == null)
            x = new Node<V>();
        if (d == key.length()) {
            x.value = value;
            x.isWord = true;
            return x;
        }
        char c = key.charAt(d);
        x.next[c] = put(x.next[c], key, value, d + 1);
        return x;
    }

    public V get(String key) {
        Node<V> x = get(root, key, 0);
        if (x == null)
            return null;
        return x.value;
    }

    private Node<V> get(Node<V> x, String key, int d) {
        if (x == null)
            return null;
        if (d == key.length())
            return x;
        char c = key.charAt(d);
        return get(x.next[c], key, d + 1);
    }

}
