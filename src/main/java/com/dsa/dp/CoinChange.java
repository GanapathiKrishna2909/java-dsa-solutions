package com.dsa.dp;

import java.util.Arrays;

/**
 * LeetCode #322 - Coin Change
 *
 * Given coins of different denominations and a total amount,
 * find the minimum number of coins needed. Return -1 if impossible.
 *
 * Example: coins=[1,2,5], amount=11 → 3 (5+5+1)
 */
public class CoinChange {

    // ─── Approach 1: DP Bottom-Up (Tabulation) ────────────────────────────────
    // Time:  O(n × m) where n = amount, m = number of coins
    // Space: O(n)
    //
    // dp[i] = minimum coins to make amount i
    // dp[0] = 0 (base case: 0 coins for amount 0)
    // dp[i] = min(dp[i - coin] + 1) for all valid coins
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1); // sentinel: impossible value
        dp[0] = 0;

        for (int i = 1; i <= amount; i++) {
            for (int coin : coins) {
                if (coin <= i) {
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }

    // ─── Approach 2: Top-Down Memoization ────────────────────────────────────
    // Time:  O(n × m), Space: O(n) for memo array + O(n) recursion stack
    public int coinChangeMemo(int[] coins, int amount) {
        int[] memo = new int[amount + 1];
        Arrays.fill(memo, -2); // -2 = not computed
        return helper(coins, amount, memo);
    }

    private int helper(int[] coins, int rem, int[] memo) {
        if (rem < 0) return -1;
        if (rem == 0) return 0;
        if (memo[rem] != -2) return memo[rem];

        int min = Integer.MAX_VALUE;
        for (int coin : coins) {
            int result = helper(coins, rem - coin, memo);
            if (result >= 0 && result < min) min = result + 1;
        }
        return memo[rem] = (min == Integer.MAX_VALUE) ? -1 : min;
    }

    // ─── Variant: Coin Change II - number of ways ─────────────────────────────
    // LeetCode #518
    // Time: O(n × m), Space: O(n)
    public int change(int amount, int[] coins) {
        int[] dp = new int[amount + 1];
        dp[0] = 1;
        for (int coin : coins) {
            for (int i = coin; i <= amount; i++) {
                dp[i] += dp[i - coin];
            }
        }
        return dp[amount];
    }
}

// Updated: 2023-08-11

// Updated: 2023-08-25

// Updated: 2023-11-03

// Updated: 2023-11-07

// Updated: 2023-11-15

// Updated: 2023-12-26

// Updated: 2024-01-10

// Updated: 2024-01-17

// Updated: 2024-01-26

// Updated: 2024-04-25

// Updated: 2024-06-05

// Updated: 2024-06-28

// Updated: 2024-07-29

// Updated: 2024-08-08

// Updated: 2024-10-12

// Updated: 2024-11-01

// Updated: 2024-11-06

// Updated: 2024-11-13

// Updated: 2024-12-31

// Updated: 2025-01-02

// Updated: 2025-01-21

// Updated: 2025-01-22

// Updated: 2025-02-02

// Updated: 2025-02-26

// Updated: 2025-03-02

// Updated: 2025-03-25

// Updated: 2025-05-02

// Updated: 2025-08-09

// Updated: 2025-09-16
