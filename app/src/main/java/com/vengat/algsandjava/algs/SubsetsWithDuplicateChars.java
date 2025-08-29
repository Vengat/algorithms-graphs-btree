package com.vengat.algsandjava.algs;

import java.util.ArrayList;

public class SubsetsWithDuplicateChars {

    static ArrayList<String> get_distinct_subsets(String s) {
        // Write your code here.
        ArrayList<String> res = new ArrayList<>();
        // res.add("");
        char[] arr = s.toCharArray();
        get_subsets(s, 0, res);
        return res;
    }

    static void get_subsets(String s, int start, ArrayList<String> res) {
        if (start == s.length()) {
            return;
        } else {
            for (int i = start; i < s.length(); i++) {
                if (i > start && s.substring(i, i + 1).equals(s.substring(start, start + 1)))
                    continue;
                if (i != start && s.substring(i - 1, i).equals(s.substring(i, i + 1)))
                    continue;
                String str = s.substring(start, i + 1);
                res.add(str);
                get_subsets(s, start + 1, res);

            }
        }
    }

    public static void main(String[] args) {
        String s = "aab";
        ArrayList<String> res = get_distinct_subsets(s);
        for (String str : res) {
            System.out.println(str);
        }
    }

    // aab ["", "a", "aa", "aab", "ab", "b"]
    // aab ["", "a", "aa", "aab", "ab", "b"]

}
