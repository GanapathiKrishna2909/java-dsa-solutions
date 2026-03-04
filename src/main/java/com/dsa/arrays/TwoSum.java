package com.dsa.arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode #1 - Two Sum
 *
 * Given an array of integers nums and an integer target, return indices
 * of the two numbers that add up to target.
 *
 * Constraints: Exactly one solution exists; same element cannot be used twice.
 */
public class TwoSum {

    // ─── Approach 1: Brute Force ──────────────────────────────────────────────
    // Time:  O(n²) — nested loops check every pair
    // Space: O(1)  — no extra data structure
    public int[] twoSumBruteForce(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        throw new IllegalArgumentException("No solution found");
    }

    // ─── Approach 2: HashMap (Optimal) ───────────────────────────────────────
    // Time:  O(n)  — single pass through array
    // Space: O(n)  — HashMap stores up to n elements
    //
    // Key insight: For each element x, we need target - x.
    // Store each element in a map and check if complement already exists.
    public int[] twoSumHashMap(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();  // value -> index
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (seen.containsKey(complement)) {
                return new int[]{seen.get(complement), i};
            }
            seen.put(nums[i], i);
        }
        throw new IllegalArgumentException("No solution found");
    }

    // ─── Approach 3: Two Pointers (sorted array variant) ─────────────────────
    // Time:  O(n log n) — due to sorting; O(n) pointer scan
    // Space: O(n)        — copy needed to preserve original indices
    //
    // Note: This approach returns VALUES, not indices (indices lost after sort)
    //       Use this when the problem asks for values or when array is pre-sorted.
    public int[] twoSumTwoPointers(int[] nums, int target) {
        int[] sorted = nums.clone();
        Arrays.sort(sorted);
        int left = 0;
        int right = sorted.length - 1;

        while (left < right) {
            int sum = sorted[left] + sorted[right];
            if (sum == target) {
                return new int[]{sorted[left], sorted[right]};
            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        throw new IllegalArgumentException("No solution found");
    }

    // Default (optimal) implementation
    public int[] twoSum(int[] nums, int target) {
        return twoSumHashMap(nums, target);
    }
}

// Updated: 2023-08-02

// Updated: 2023-09-12

// Updated: 2023-10-11

// Updated: 2023-12-25

// Updated: 2024-02-28

// Updated: 2024-03-06

// Updated: 2024-04-12

// Updated: 2024-04-25

// Updated: 2024-09-30

// Updated: 2024-10-14

// Updated: 2024-11-12

// Updated: 2024-11-21

// Updated: 2024-11-21

// Updated: 2024-12-06

// Updated: 2024-12-06

// Updated: 2024-12-13

// Updated: 2024-12-17

// Updated: 2024-12-30

// Updated: 2025-02-06

// Updated: 2025-04-02

// Updated: 2025-05-21

// Updated: 2025-05-24

// Updated: 2025-06-20

// Updated: 2025-07-13

// Updated: 2025-07-25

// Updated: 2025-08-11

// Updated: 2025-09-23

// Updated: 2025-11-12

// Updated: 2025-11-19

// Updated: 2025-12-01

// Updated: 2025-12-03

// Updated: 2026-02-04

// Updated: 2026-03-04
