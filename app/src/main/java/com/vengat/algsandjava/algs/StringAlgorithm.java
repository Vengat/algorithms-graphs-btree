package com.vengat.algsandjava.algs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StringAlgorithm {
    public String longest_substring_without_repeating_chars_v2(String s) {
        int n = s.length();
        int i = 0;
        int j = 0;
        int max = 0;
        int start = 0; // Start index of the longest substring
        boolean[] exist = new boolean[256];
        while (j < n) {
            if (!exist[s.charAt(j)]) {
                exist[s.charAt(j)] = true;
                j++;
                if (j - i > max) {
                    max = j - i;
                    start = i; // Update start index when a longer substring is found
                }
            } else {
                exist[s.charAt(i)] = false;
                i++;
            }
        }
        return s.substring(start, start + max); // Use start and max to return the correct substring
    }

    public String longest_substring_without_repeating_chars(String s) {
        int n = s.length();
        if (n == 0)
            return "";

        int[] dp = new int[n];
        int[] last_seen = new int[256];
        Arrays.fill(last_seen, -1);

        dp[0] = 1;
        last_seen[s.charAt(0)] = 0;
        int max_len = 1;
        int start = 0;

        for (int i = 1; i < n; i++) {
            int last_index = last_seen[s.charAt(i)];
            if (last_index == -1 || i - dp[i - 1] > last_index) {
                dp[i] = dp[i - 1] + 1;
            } else {
                dp[i] = i - last_index;
            }
            last_seen[s.charAt(i)] = i;

            if (dp[i] > max_len) {
                max_len = dp[i];
                start = i - max_len + 1;
            }
        }

        return s.substring(start, start + max_len);
    }

    // group anagram
    public List<List<String>> group_anagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>();
        Map<String, List<String>> map = new HashMap<>();
        for (String str : strs) {
            char[] arr = str.toCharArray();
            Arrays.sort(arr);
            String key = new String(arr);
            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }
            map.get(key).add(str);
        }
        res.addAll(map.values());
        return res;
    }

    public String reverse_string(String s) {
        char[] arr = s.toCharArray();
        int i = 0;
        int j = s.length() - 1;
        while (i < j) {
            char temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        return new String(arr);
    }

    public String reverse_words_in_a_string(String s) {
        String[] arr = s.split(" ");
        StringBuilder sb = new StringBuilder();
        for (int i = arr.length - 1; i >= 0; i--) {
            if (!arr[i].equals("")) {
                sb.append(arr[i]).append(" ");
            }
        }
        return sb.length() == 0 ? "" : sb.substring(0, sb.length() - 1);
    }

}
