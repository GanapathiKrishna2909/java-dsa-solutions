package com.dsa.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * LeetCode #15 - 3Sum
 *
 * Find all unique triplets [a,b,c] in nums such that a + b + c = 0.
 * Solution must not contain duplicate triplets.
 *
 * Example: [-1,0,1,2,-1,-4] → [[-1,-1,2],[-1,0,1]]
 */
public class ThreeSum {

    // ─── Approach 1: Sort + Two Pointers (Optimal) ───────────────────────────
    // Time:  O(n²) — O(n log n) sort + O(n) for each of n outer iterations
    // Space: O(1)  — ignoring output list
    //
    // Fix i as the first element, then use two pointers for the remaining sum.
    // Skip duplicates for i, left, right to avoid duplicate triplets.
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);  // Sort first

        for (int i = 0; i < nums.length - 2; i++) {
            // Early termination: smallest element > 0 means no zero-sum possible
            if (nums[i] > 0) break;
            // Skip duplicates for the first element
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    result.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    // Skip duplicates for left and right pointers
                    while (left < right && nums[left] == nums[left + 1]) left++;
                    while (left < right && nums[right] == nums[right - 1]) right--;
                    left++;
                    right--;
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return result;
    }

    // ─── Approach 2: HashSet (without sorting) ───────────────────────────────
    // Time:  O(n²) — but with higher constant factor
    // Space: O(n)  — HashSet for duplicates
    public List<List<Integer>> threeSumHashSet(int[] nums) {
        Set<List<Integer>> resultSet = new HashSet<>();
        Set<Integer> seen = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {
            Set<Integer> window = new HashSet<>();
            for (int j = i + 1; j < nums.length; j++) {
                int complement = -nums[i] - nums[j];
                if (window.contains(complement)) {
                    List<Integer> triplet = Arrays.asList(nums[i], nums[j], complement);
                    triplet.sort(null);
                    resultSet.add(triplet);
                }
                window.add(nums[j]);
            }
        }
        return new ArrayList<>(resultSet);
    }

    // Closest sum variant: find triplet with sum closest to target
    // Time: O(n²), Space: O(1)
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int closest = nums[0] + nums[1] + nums[2];

        for (int i = 0; i < nums.length - 2; i++) {
            int left = i + 1, right = nums.length - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (Math.abs(sum - target) < Math.abs(closest - target)) {
                    closest = sum;
                }
                if (sum < target) left++;
                else if (sum > target) right--;
                else return sum; // exact match
            }
        }
        return closest;
    }
}

// Updated: 2023-06-30

// Updated: 2023-07-13

// Updated: 2023-07-13

// Updated: 2023-07-17

// Updated: 2023-08-11

// Updated: 2023-08-15

// Updated: 2023-08-22

// Updated: 2023-11-27

// Updated: 2024-01-01

// Updated: 2024-05-03

// Updated: 2024-05-24

// Updated: 2024-05-31

// Updated: 2024-05-31

// Updated: 2024-06-24

// Updated: 2024-07-22

// Updated: 2024-10-14

// Updated: 2024-11-29

// Updated: 2025-01-01

// Updated: 2025-01-21

// Updated: 2025-01-23

// Updated: 2025-02-25

// Updated: 2025-04-03

// Updated: 2025-05-27

// Updated: 2025-06-03

// Updated: 2025-06-10

// Updated: 2025-08-22

// Updated: 2025-11-18

// Updated: 2025-12-22

// Updated: 2025-12-30

// Updated: 2026-01-14

// Updated: 2026-02-07

// Updated: 2026-02-13
