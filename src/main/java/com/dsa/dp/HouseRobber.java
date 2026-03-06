package com.dsa.dp;

/**
 * LeetCode #198 - House Robber
 * LeetCode #213 - House Robber II (circular)
 *
 * Rob houses for max money; cannot rob two adjacent houses.
 */
public class HouseRobber {

    // ─── Approach 1: DP Tabulation ────────────────────────────────────────────
    // Time: O(n), Space: O(n)
    public int rob(int[] nums) {
        if (nums.length == 1) return nums[0];
        int[] dp = new int[nums.length];
        dp[0] = nums[0];
        dp[1] = Math.max(nums[0], nums[1]);
        for (int i = 2; i < nums.length; i++)
            dp[i] = Math.max(dp[i-1], dp[i-2] + nums[i]);
        return dp[nums.length - 1];
    }

    // ─── Approach 2: Space-optimized ─────────────────────────────────────────
    // Time: O(n), Space: O(1)
    public int robOptimized(int[] nums) {
        int prev2 = 0, prev1 = 0;
        for (int num : nums) {
            int curr = Math.max(prev1, prev2 + num);
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }

    // ─── House Robber II: Circular array ─────────────────────────────────────
    // Cannot rob both first and last house (they are adjacent in circle).
    // Solution: max(rob[0..n-2], rob[1..n-1])
    public int robCircular(int[] nums) {
        if (nums.length == 1) return nums[0];
        return Math.max(
            robRange(nums, 0, nums.length - 2),
            robRange(nums, 1, nums.length - 1)
        );
    }

    private int robRange(int[] nums, int start, int end) {
        int prev2 = 0, prev1 = 0;
        for (int i = start; i <= end; i++) {
            int curr = Math.max(prev1, prev2 + nums[i]);
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
}

// Updated: 2023-07-06

// Updated: 2023-09-11

// Updated: 2023-10-06

// Updated: 2023-11-08

// Updated: 2024-01-31

// Updated: 2024-03-14

// Updated: 2024-04-10

// Updated: 2024-05-11

// Updated: 2024-06-27

// Updated: 2024-08-01

// Updated: 2024-09-06

// Updated: 2024-09-06

// Updated: 2024-09-19

// Updated: 2024-09-24

// Updated: 2024-10-01

// Updated: 2024-10-04

// Updated: 2025-02-12

// Updated: 2025-03-13

// Updated: 2025-03-26

// Updated: 2025-04-15

// Updated: 2025-04-29

// Updated: 2025-06-11

// Updated: 2025-07-15

// Updated: 2025-07-29

// Updated: 2025-08-14

// Updated: 2025-09-25

// Updated: 2025-10-13

// Updated: 2025-11-19

// Updated: 2026-01-21

// Updated: 2026-02-03

// Updated: 2026-02-03

// Updated: 2026-02-09

// Updated: 2026-03-06
