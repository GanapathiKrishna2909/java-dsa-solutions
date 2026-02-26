package com.dsa.dp;

/**
 * LeetCode #70 - Climbing Stairs
 *
 * Climb n steps; can take 1 or 2 steps at a time. How many distinct ways?
 *
 * This is essentially Fibonacci (ways(n) = ways(n-1) + ways(n-2)).
 */
public class ClimbingStairs {

    // ─── Approach 1: DP (bottom-up) ──────────────────────────────────────────
    // Time: O(n), Space: O(n)
    public int climbStairsDP(int n) {
        if (n <= 2) return n;
        int[] dp = new int[n + 1];
        dp[1] = 1; dp[2] = 2;
        for (int i = 3; i <= n; i++) dp[i] = dp[i-1] + dp[i-2];
        return dp[n];
    }

    // ─── Approach 2: Space-optimized ─────────────────────────────────────────
    // Time: O(n), Space: O(1)
    public int climbStairs(int n) {
        if (n <= 2) return n;
        int a = 1, b = 2;
        for (int i = 3; i <= n; i++) { int c = a + b; a = b; b = c; }
        return b;
    }

    // ─── Variant: k steps allowed ─────────────────────────────────────────────
    public int climbStairsK(int n, int k) {
        int[] dp = new int[n + 1];
        dp[0] = 1;
        for (int i = 1; i <= n; i++)
            for (int j = 1; j <= k && i - j >= 0; j++)
                dp[i] += dp[i - j];
        return dp[n];
    }
}

// Updated: 2023-08-27

// Updated: 2023-09-22

// Updated: 2023-10-13

// Updated: 2023-10-23

// Updated: 2023-12-21

// Updated: 2024-01-08

// Updated: 2024-02-21

// Updated: 2024-06-05

// Updated: 2024-07-14

// Updated: 2024-09-12

// Updated: 2024-10-19

// Updated: 2024-11-24

// Updated: 2024-12-09

// Updated: 2024-12-29

// Updated: 2025-01-02

// Updated: 2025-01-18

// Updated: 2025-01-23

// Updated: 2025-02-23

// Updated: 2025-05-31

// Updated: 2025-06-09

// Updated: 2025-06-10

// Updated: 2025-06-19

// Updated: 2025-07-09

// Updated: 2025-07-11

// Updated: 2025-07-17

// Updated: 2025-08-11

// Updated: 2025-09-12

// Updated: 2025-10-08

// Updated: 2025-11-23

// Updated: 2025-12-16

// Updated: 2026-02-26
