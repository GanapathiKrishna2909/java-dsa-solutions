package com.dsa.arrays;

/**
 * LeetCode #238 - Product of Array Except Self
 *
 * Return an array where output[i] = product of all nums except nums[i].
 * Must solve in O(n) time WITHOUT division.
 *
 * Example: [1,2,3,4] → [24,12,8,6]
 */
public class ProductExceptSelf {

    // ─── Approach 1: Left × Right prefix products ────────────────────────────
    // Time:  O(n) — two linear scans
    // Space: O(n) — two prefix arrays (left, right)
    //
    // Key insight:
    //   result[i] = product of all elements LEFT of i × product of all RIGHT of i
    //   Precompute prefix products from left and right separately.
    public int[] productExceptSelfTwoArrays(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];   // left[i] = product of nums[0..i-1]
        int[] right = new int[n];  // right[i] = product of nums[i+1..n-1]

        left[0] = 1;
        for (int i = 1; i < n; i++) {
            left[i] = left[i - 1] * nums[i - 1];
        }

        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            right[i] = right[i + 1] * nums[i + 1];
        }

        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            result[i] = left[i] * right[i];
        }
        return result;
    }

    // ─── Approach 2: O(1) extra space ────────────────────────────────────────
    // Time:  O(n)
    // Space: O(1) — output array doesn't count per problem convention
    //
    // Reuse the result array as the left prefix, then apply right product on-the-fly.
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];

        // Build left prefix in result[]
        result[0] = 1;
        for (int i = 1; i < n; i++) {
            result[i] = result[i - 1] * nums[i - 1];
        }

        // Multiply right prefix on-the-fly
        int rightProduct = 1;
        for (int i = n - 1; i >= 0; i--) {
            result[i] *= rightProduct;
            rightProduct *= nums[i];
        }
        return result;
    }
}

// Updated: 2023-07-08

// Updated: 2023-08-10

// Updated: 2023-09-18

// Updated: 2023-10-22

// Updated: 2023-11-08

// Updated: 2023-11-30

// Updated: 2024-01-01

// Updated: 2024-01-23

// Updated: 2024-03-26

// Updated: 2024-05-09

// Updated: 2024-06-21

// Updated: 2024-09-19

// Updated: 2025-01-21

// Updated: 2025-02-25

// Updated: 2025-03-22

// Updated: 2025-03-25

// Updated: 2025-03-31

// Updated: 2025-04-21

// Updated: 2025-05-07

// Updated: 2025-06-24

// Updated: 2025-06-29

// Updated: 2025-07-11

// Updated: 2025-07-24

// Updated: 2025-09-15

// Updated: 2025-09-16

// Updated: 2025-09-30

// Updated: 2025-10-29

// Updated: 2025-11-11

// Updated: 2025-12-17
