package com.vengat.algsandjava.algs;

public class Hashing {

    static int hash(String s) {
        // Write your code here.
        int hash = 0;
        for (int i = 0; i < s.length(); i++) {
            hash += s.charAt(i);
        }
        return hash;
    }

    static int hash_using_primarynumber(String s) {
        // Write your code here.
        int hash = 0;
        int p = 31;
        int m = 1_000_000_007;
        for (int i = 0; i < s.length(); i++) {
            hash = (hash + (s.charAt(i) - 'a' + 1) * (int) Math.pow(p, i)) % m;
        }
        return hash;
    }

    public static void main(String[] args) {
        System.out.println(hash("hello"));
    }

}
