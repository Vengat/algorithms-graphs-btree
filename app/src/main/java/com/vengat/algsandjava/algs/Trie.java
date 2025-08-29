package com.vengat.algsandjava.algs;

public class Trie {

    private static int R = 256;
    private Node root;

    public static class Node {
        int frequency;
        private boolean isWord;
        private Object value;
        private Node[] next = new Node[R];
    }

    public void put(String key, Object value) {
        root = put(root, key, value, 0);
    }

    private Node put(Node x, String key, Object value, int d) {
        if (x == null)
            x = new Node();
        if (d == key.length()) {
            x.value = value;
            x.isWord = true;
            return x;
        }
        char c = key.charAt(d);
        x.next[c] = put(x.next[c], key, value, d + 1);
        return x;
    }

    public Object get(String key) {
        Node x = get(root, key, 0);
        if (x == null)
            return null;
        return x.value;
    }

    private Node get(Node x, String key, int d) {
        if (x == null)
            return null;
        if (d == key.length())
            return x;
        char c = key.charAt(d);
        return get(x.next[c], key, d + 1);
    }

    public boolean contains(String key) {
        return get(key) != null;
    }

    public void delete(String key) {
        root = delete(root, key, 0);
    }

    private Node delete(Node x, String key, int d) {
        if (x == null)
            return null;
        if (d == key.length()) {
            x.value = null;
            x.isWord = false;
        } else {
            char c = key.charAt(d);
            x.next[c] = delete(x.next[c], key, d + 1);
        }
        if (x.isWord)
            return x;
        for (int c = 0; c < R; c++)
            if (x.next[c] != null)
                return x;
        return null;
    }

    public static void main(String[] args) {
        Trie trie = new Trie();
        trie.put("hello", 1);
        trie.put("world", 2);
        trie.put("hell", 3);
        System.out.println(trie.get("hello"));
        System.out.println(trie.get("world"));
        System.out.println(trie.get("hell"));
        System.out.println(trie.contains("hello"));
        System.out.println(trie.contains("world"));
        System.out.println(trie.contains("hell"));
        trie.delete("hello");
        System.out.println(trie.contains("hello"));
    }
}
