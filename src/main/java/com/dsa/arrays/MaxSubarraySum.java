package com.dsa.arrays;

/**
 * LeetCode #53 - Maximum Subarray Sum (Kadane's Algorithm)
 *
 * Given an integer array nums, find the subarray with the largest sum
 * and return its sum.
 *
 * Example: [-2,1,-3,4,-1,2,1,-5,4] → 6 (subarray [4,-1,2,1])
 */
public class MaxSubarraySum {

    // ─── Approach 1: Brute Force ──────────────────────────────────────────────
    // Time:  O(n²) — enumerate all subarrays
    // Space: O(1)
    public int maxSubarrayBrute(int[] nums) {
        int maxSum = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            int currentSum = 0;
            for (int j = i; j < nums.length; j++) {
                currentSum += nums[j];
                maxSum = Math.max(maxSum, currentSum);
            }
        }
        return maxSum;
    }

    // ─── Approach 2: Kadane's Algorithm (Optimal) ────────────────────────────
    // Time:  O(n) — single pass
    // Space: O(1)
    //
    // Key insight: At each position i, decide whether to:
    //   (a) Extend the current subarray: currentMax + nums[i]
    //   (b) Start a new subarray at i: nums[i]
    // This is equivalent to: currentMax = max(nums[i], currentMax + nums[i])
    public int maxSubarrayKadane(int[] nums) {
        int maxSum = nums[0];
        int currentMax = nums[0];

        for (int i = 1; i < nums.length; i++) {
            // Either extend or restart
            currentMax = Math.max(nums[i], currentMax + nums[i]);
            maxSum = Math.max(maxSum, currentMax);
        }
        return maxSum;
    }

    // ─── Approach 3: Divide and Conquer ──────────────────────────────────────
    // Time:  O(n log n) — T(n) = 2T(n/2) + O(n)
    // Space: O(log n)   — recursion stack depth
    //
    // Useful for understanding divide & conquer, but Kadane is simpler.
    public int maxSubarrayDivideConquer(int[] nums) {
        return divideConquer(nums, 0, nums.length - 1);
    }

    private int divideConquer(int[] nums, int left, int right) {
        if (left == right) return nums[left];

        int mid = left + (right - left) / 2;
        int leftMax = divideConquer(nums, left, mid);
        int rightMax = divideConquer(nums, mid + 1, right);
        int crossMax = maxCrossing(nums, left, mid, right);

        return Math.max(Math.max(leftMax, rightMax), crossMax);
    }

    private int maxCrossing(int[] nums, int left, int mid, int right) {
        // Find max suffix ending at mid
        int leftSum = Integer.MIN_VALUE, sum = 0;
        for (int i = mid; i >= left; i--) {
            sum += nums[i];
            leftSum = Math.max(leftSum, sum);
        }
        // Find max prefix starting at mid+1
        int rightSum = Integer.MIN_VALUE;
        sum = 0;
        for (int i = mid + 1; i <= right; i++) {
            sum += nums[i];
            rightSum = Math.max(rightSum, sum);
        }
        return leftSum + rightSum;
    }

    // ─── Approach 4: Kadane with subarray bounds tracking ────────────────────
    // Time:  O(n)
    // Space: O(1)
    public int[] maxSubarrayWithBounds(int[] nums) {
        int maxSum = nums[0], currentMax = nums[0];
        int start = 0, end = 0, tempStart = 0;

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > currentMax + nums[i]) {
                currentMax = nums[i];
                tempStart = i;
            } else {
                currentMax += nums[i];
            }
            if (currentMax > maxSum) {
                maxSum = currentMax;
                start = tempStart;
                end = i;
            }
        }
        return new int[]{maxSum, start, end};
    }

    public int maxSubarray(int[] nums) {
        return maxSubarrayKadane(nums);
    }
}

// Updated: 2023-07-21

// Updated: 2023-08-21

// Updated: 2023-08-31

// Updated: 2023-09-11

// Updated: 2023-09-19

// Updated: 2023-10-11

// Updated: 2024-01-03

// Updated: 2024-03-14

// Updated: 2024-03-20

// Updated: 2024-05-09

// Updated: 2024-05-10

// Updated: 2024-05-23

// Updated: 2024-07-16

// Updated: 2024-10-27

// Updated: 2025-04-08

// Updated: 2025-04-17

// Updated: 2025-04-24

// Updated: 2025-07-01

// Updated: 2025-08-11

// Updated: 2025-09-25

// Updated: 2025-10-07

// Updated: 2025-11-16

// Updated: 2025-12-08

// Updated: 2026-01-01

// Updated: 2026-01-01

// Updated: 2026-02-06

// Updated: 2026-02-17

// Updated: 2026-02-25

// Updated: 2026-02-28

// Updated: 2026-03-04
