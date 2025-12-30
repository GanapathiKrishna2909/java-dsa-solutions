package com.dsa.dp;

/**
 * LeetCode #1143 - Longest Common Subsequence (LCS)
 *
 * Find the length of the longest subsequence common to both strings.
 * A subsequence maintains relative order but need not be contiguous.
 *
 * Example: text1="abcde", text2="ace" → 3 (ace)
 */
public class LongestCommonSubsequence {

    // ─── Approach 1: 2D DP ────────────────────────────────────────────────────
    // Time:  O(m × n)
    // Space: O(m × n)
    // dp[i][j] = LCS of text1[0..i-1] and text2[0..j-1]
    public int lcs(String text1, String text2) {
        int m = text1.length(), n = text2.length();
        int[][] dp = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1; // Characters match
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]); // Skip one char
                }
            }
        }
        return dp[m][n];
    }

    // ─── Approach 2: Space-optimized (2 rows) ────────────────────────────────
    // Time:  O(m × n), Space: O(min(m, n))
    public int lcsOptimized(String text1, String text2) {
        if (text1.length() < text2.length()) { String t = text1; text1 = text2; text2 = t; }
        int m = text1.length(), n = text2.length();
        int[] dp = new int[n + 1];

        for (int i = 1; i <= m; i++) {
            int prev = 0;
            for (int j = 1; j <= n; j++) {
                int temp = dp[j];
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) dp[j] = prev + 1;
                else dp[j] = Math.max(dp[j], dp[j - 1]);
                prev = temp;
            }
        }
        return dp[n];
    }

    // Reconstruct the actual LCS string
    public String lcString(String text1, String text2) {
        int m = text1.length(), n = text2.length();
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 1; i <= m; i++)
            for (int j = 1; j <= n; j++)
                if (text1.charAt(i-1) == text2.charAt(j-1)) dp[i][j] = dp[i-1][j-1] + 1;
                else dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);

        StringBuilder sb = new StringBuilder();
        int i = m, j = n;
        while (i > 0 && j > 0) {
            if (text1.charAt(i-1) == text2.charAt(j-1)) { sb.append(text1.charAt(i-1)); i--; j--; }
            else if (dp[i-1][j] > dp[i][j-1]) i--;
            else j--;
        }
        return sb.reverse().toString();
    }
}

// Updated: 2023-08-03

// Updated: 2023-09-08

// Updated: 2023-09-29

// Updated: 2023-09-29

// Updated: 2023-10-10

// Updated: 2023-11-01

// Updated: 2023-11-14

// Updated: 2024-01-01

// Updated: 2024-02-29

// Updated: 2024-03-18

// Updated: 2024-04-15

// Updated: 2024-04-20

// Updated: 2024-07-08

// Updated: 2024-07-15

// Updated: 2024-07-31

// Updated: 2024-08-04

// Updated: 2024-08-06

// Updated: 2024-09-19

// Updated: 2024-11-25

// Updated: 2025-01-17

// Updated: 2025-01-31

// Updated: 2025-02-26

// Updated: 2025-06-27

// Updated: 2025-07-24

// Updated: 2025-09-08

// Updated: 2025-10-21

// Updated: 2025-11-11

// Updated: 2025-12-19

// Updated: 2025-12-30
