package com.vengat.algsandjava.algs;
import java.util.ArrayList;
import java.util.Collections;

public class GenerateAllCombinations {
    
   
    static ArrayList<ArrayList<Integer>> generate_all_combinations(ArrayList<Integer> arr, Integer target) {
        // Write your code here.
        ArrayList<ArrayList<Integer>> res = new ArrayList<>();
        ArrayList<Integer> nums = new ArrayList<>();
        Collections.sort(arr);
        boolean[] used = new boolean[arr.size()];
        generate_all(arr, nums, target, 0, res, used);
        return res;
    }
    
    static void generate_all(ArrayList<Integer> arr, ArrayList<Integer> nums, Integer target, int index, ArrayList<ArrayList<Integer>> res, boolean[] used) {
        
        int currentSum = nums.stream().mapToInt(Integer::intValue).sum();
        
        if (currentSum == target) {
            res.add(new ArrayList<>(nums));
            return;
        } 
        
        if (currentSum > target || index == arr.size()) {
            return;
        }
            for(int i = index; i < arr.size(); i++) {
                if (i != index && arr.get(i).equals(arr.get(i - 1))) continue;
                if (!used[i]) {
                    if (arr.get(i) + currentSum <= target) {
                        
                        used[i] = true;
                        nums.add(arr.get(i));
                        generate_all(arr, nums, target, i + 1, res, used);
                        used[i] = false;
                        nums.remove(nums.size() - 1);
                    }
                 }
            }
        
    }


}
