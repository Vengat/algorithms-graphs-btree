package com.vengat.algsandjava.algs;

import java.util.ArrayList;
import java.util.Collections;

public class PermuteArray {
    
    static ArrayList<ArrayList<Integer>> get_permutations(ArrayList<Integer> arr) {
        // Write your code here.
        Collections.sort(arr);
        ArrayList<ArrayList<Integer>> perms = new ArrayList<>();
        getAllPermutations(perms,arr, 0);
        return perms;
    }
    
    static void getAllPermutations(ArrayList<ArrayList<Integer>> perms, ArrayList<Integer> arr, int start) {
        
        if (start == arr.size() - 1) {
            perms.add(new ArrayList<Integer>(arr));
            return;
        } else {
            for (int i = 0; i < arr.size(); i++){
                if (i > start && arr.get(i).equals(arr.get(start))) continue;
                if (i != start && arr.get(i).equals(arr.get(i - 1))) continue;
                Collections.swap(arr, start, i);
                getAllPermutations(perms, arr, start + 1);
                Collections.swap(arr, start, i);
            }
        }
    }

}
