package com.vengat.algsandjava.algs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class KSum {

    static ArrayList<ArrayList<Integer>> generate_all_combinations(ArrayList<Integer> arr, Integer target) {

        ArrayList<ArrayList<Integer>> combinations = new ArrayList<>();
        ArrayList<Integer> current = new ArrayList<>();
        generate_all_combinations(arr, target, 0, current, combinations);
        return combinations;
    }

    static void generate_all_combinations(ArrayList<Integer> arr, Integer target, Integer j, ArrayList<Integer> current,
            ArrayList<ArrayList<Integer>> combinations) {
        if (target == 0) {
            ArrayList<Integer> temp = new ArrayList<>(current);
            combinations.add(temp);
            return;
        }

        for (int i = j; i < arr.size(); i++) {
            if (target - arr.get(i) >= 0) {
                current.add(arr.get(i));
                generate_all_combinations(arr, target - arr.get(i), i, current, combinations);
                current.remove(current.size() - 1);
            }
        }
    }

    public static List<List<Integer>> threeSum(int[] nums, int target) {
        Arrays.sort(nums); // Sort the array to use two pointers
        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < nums.length - 2; i++) {
            // Skip duplicate elements
            if (i > 0 && nums[i] == nums[i - 1])
                continue;

            int left = i + 1, right = nums.length - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == target) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));

                    // Skip duplicate elements
                    while (left < right && nums[left] == nums[left + 1])
                        left++;
                    while (left < right && nums[right] == nums[right - 1])
                        right--;

                    left++;
                    right--;
                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return result;
    }

    public static List<List<Integer>> kSum(int[] nums, int target, int k) {
        Arrays.sort(nums); // Sort the array
        return kSumHelper(nums, target, k, 0);
    }

    private static List<List<Integer>> kSumHelper(int[] nums, int target, int k, int index) {
        List<List<Integer>> res = new ArrayList<>();
        if (k == 2) { // Base case: 2Sum problem
            int i = index, j = nums.length - 1;
            while (i < j) {
                if (nums[i] + nums[j] == target) {
                    res.add(Arrays.asList(nums[i], nums[j]));
                    while (i < j && nums[i] == nums[i + 1])
                        i++; // Skip duplicates
                    while (i < j && nums[j] == nums[j - 1])
                        j--; // Skip duplicates
                    i++;
                    j--;
                } else if (nums[i] + nums[j] < target) {
                    i++;
                } else {
                    j--;
                }
            }
            
        } else {
            // k = 3
            // 0 1 2 3 4 5 6 7 8 9
            // nums.length = 10, k = 3, index = 0  => 10 - 3 + 1 = 8
            for (int i = index; i < nums.length - k + 1; i++) {
                if (i > index && nums[i] == nums[i - 1])
                    continue; // Skip duplicates
                List<List<Integer>> temp = kSumHelper(nums, target - nums[i], k - 1, i + 1);
                for (List<Integer> t : temp) {
                    t.add(0, nums[i]);
                }
                res.addAll(temp);
            }
        }
        return res;
    }
}
