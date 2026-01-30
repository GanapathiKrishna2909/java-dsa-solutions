package com.dsa.dp;

/**
 * 0/1 Knapsack Problem
 *
 * Given n items with weights and values, and a knapsack capacity W,
 * maximize total value without exceeding capacity.
 * Each item can be taken at most once (0/1).
 *
 * Classic DP problem. Multiple variants below.
 */
public class KnapsackProblem {

    // ─── Approach 1: 2D DP Table ──────────────────────────────────────────────
    // Time:  O(n × W)
    // Space: O(n × W)
    //
    // dp[i][w] = max value using first i items with capacity w
    // Base: dp[0][w] = 0 (no items), dp[i][0] = 0 (no capacity)
    // Transition:
    //   if weight[i-1] > w: dp[i][w] = dp[i-1][w]  (can't take item i)
    //   else: dp[i][w] = max(dp[i-1][w], dp[i-1][w-weight[i-1]] + value[i-1])
    public int knapsack2D(int[] weights, int[] values, int W) {
        int n = weights.length;
        int[][] dp = new int[n + 1][W + 1];

        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= W; w++) {
                dp[i][w] = dp[i - 1][w]; // Don't take item i
                if (weights[i - 1] <= w) {
                    dp[i][w] = Math.max(dp[i][w], dp[i - 1][w - weights[i - 1]] + values[i - 1]);
                }
            }
        }
        return dp[n][W];
    }

    // ─── Approach 2: Space-optimized (1D rolling array) ──────────────────────
    // Time:  O(n × W)
    // Space: O(W) — only one row needed at a time
    //
    // Iterate w in REVERSE to avoid using updated values in same iteration.
    public int knapsack1D(int[] weights, int[] values, int W) {
        int[] dp = new int[W + 1];
        for (int i = 0; i < weights.length; i++) {
            for (int w = W; w >= weights[i]; w--) {
                dp[w] = Math.max(dp[w], dp[w - weights[i]] + values[i]);
            }
        }
        return dp[W];
    }

    // ─── Approach 3: Backtrack the chosen items ───────────────────────────────
    public int[] knapsackItems(int[] weights, int[] values, int W) {
        int n = weights.length;
        int[][] dp = new int[n + 1][W + 1];
        for (int i = 1; i <= n; i++)
            for (int w = 0; w <= W; w++) {
                dp[i][w] = dp[i-1][w];
                if (weights[i-1] <= w) dp[i][w] = Math.max(dp[i][w], dp[i-1][w-weights[i-1]] + values[i-1]);
            }

        // Backtrack to find which items were taken
        boolean[] taken = new boolean[n];
        int w = W;
        for (int i = n; i > 0; i--) {
            if (dp[i][w] != dp[i-1][w]) {
                taken[i-1] = true;
                w -= weights[i-1];
            }
        }
        java.util.List<Integer> items = new java.util.ArrayList<>();
        for (int i = 0; i < n; i++) if (taken[i]) items.add(i);
        return items.stream().mapToInt(Integer::intValue).toArray();
    }
}

// Updated: 2023-07-31

// Updated: 2023-11-03

// Updated: 2023-11-17

// Updated: 2023-12-12

// Updated: 2024-01-08

// Updated: 2024-01-18

// Updated: 2024-02-09

// Updated: 2024-02-27

// Updated: 2024-05-11

// Updated: 2024-07-16

// Updated: 2024-07-23

// Updated: 2024-08-21

// Updated: 2024-08-30

// Updated: 2024-09-11

// Updated: 2024-09-24

// Updated: 2024-10-08

// Updated: 2024-10-24

// Updated: 2024-12-24

// Updated: 2024-12-29

// Updated: 2025-04-16

// Updated: 2025-07-08

// Updated: 2025-08-19

// Updated: 2025-08-26

// Updated: 2025-08-28

// Updated: 2026-01-28

// Updated: 2026-01-30
