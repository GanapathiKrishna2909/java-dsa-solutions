package com.dsa.strings;

/**
 * LeetCode #5 - Longest Palindromic Substring
 * LeetCode #647 - Palindromic Substrings (count)
 *
 * Find the longest palindromic substring in s.
 * Example: "babad" → "bab" (or "aba"); "cbbd" → "bb"
 */
public class PalindromicSubstring {

    // ─── Approach 1: Expand Around Center ────────────────────────────────────
    // Time:  O(n²) — n centers, each expansion up to O(n)
    // Space: O(1)
    //
    // Key insight: Every palindrome has a center (single char or between two chars).
    // There are 2n-1 possible centers. Expand outward as long as chars match.
    private int start = 0, maxLen = 0;

    public String longestPalindrome(String s) {
        if (s.length() < 2) return s;

        for (int i = 0; i < s.length(); i++) {
            expandFromCenter(s, i, i);     // odd-length palindrome
            expandFromCenter(s, i, i + 1); // even-length palindrome
        }
        return s.substring(start, start + maxLen);
    }

    private void expandFromCenter(String s, int left, int right) {
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        int len = right - left - 1;
        if (len > maxLen) {
            maxLen = len;
            start = left + 1;
        }
    }

    // ─── Approach 2: Dynamic Programming ─────────────────────────────────────
    // Time:  O(n²)
    // Space: O(n²) — dp table
    //
    // dp[i][j] = true if s[i..j] is a palindrome
    // Base: dp[i][i] = true, dp[i][i+1] = (s[i]==s[i+1])
    // Transition: dp[i][j] = dp[i+1][j-1] && s[i]==s[j]
    public String longestPalindromeDP(String s) {
        int n = s.length();
        boolean[][] dp = new boolean[n][n];
        String result = s.substring(0, 1);

        // All single characters are palindromes
        for (int i = 0; i < n; i++) dp[i][i] = true;

        // Check length 2 substrings
        for (int i = 0; i < n - 1; i++) {
            if (s.charAt(i) == s.charAt(i + 1)) {
                dp[i][i + 1] = true;
                result = s.substring(i, i + 2);
            }
        }

        // Check lengths 3 and above
        for (int len = 3; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {
                int j = i + len - 1;
                if (s.charAt(i) == s.charAt(j) && dp[i + 1][j - 1]) {
                    dp[i][j] = true;
                    if (len > result.length()) result = s.substring(i, j + 1);
                }
            }
        }
        return result;
    }

    // ─── Approach 3: Manacher's Algorithm ────────────────────────────────────
    // Time:  O(n) — linear time using previously computed palindrome info
    // Space: O(n)
    public String longestPalindromeManacher(String s) {
        // Transform s into T: "abc" -> "#a#b#c#"
        StringBuilder sb = new StringBuilder("#");
        for (char c : s.toCharArray()) sb.append(c).append('#');
        String T = sb.toString();
        int n = T.length();
        int[] P = new int[n]; // P[i] = radius of palindrome centered at i
        int center = 0, right = 0;

        for (int i = 0; i < n; i++) {
            if (i < right) P[i] = Math.min(right - i, P[2 * center - i]);
            while (i - P[i] - 1 >= 0 && i + P[i] + 1 < n
                   && T.charAt(i - P[i] - 1) == T.charAt(i + P[i] + 1)) {
                P[i]++;
            }
            if (i + P[i] > right) {
                center = i;
                right = i + P[i];
            }
        }

        int maxRadius = 0, maxCenter = 0;
        for (int i = 0; i < n; i++) {
            if (P[i] > maxRadius) { maxRadius = P[i]; maxCenter = i; }
        }
        int start2 = (maxCenter - maxRadius) / 2;
        return s.substring(start2, start2 + maxRadius);
    }

    // Count all palindromic substrings (LeetCode #647)
    // Time: O(n²), Space: O(1)
    public int countSubstrings(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            count += expandCount(s, i, i);     // odd
            count += expandCount(s, i, i + 1); // even
        }
        return count;
    }

    private int expandCount(String s, int left, int right) {
        int count = 0;
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            count++;
            left--;
            right++;
        }
        return count;
    }
}

// Updated: 2023-07-23

// Updated: 2023-08-17

// Updated: 2023-09-16

// Updated: 2023-11-23

// Updated: 2024-01-17

// Updated: 2024-03-12

// Updated: 2024-03-21

// Updated: 2024-07-05

// Updated: 2024-07-29

// Updated: 2024-09-06

// Updated: 2024-10-25

// Updated: 2024-11-06

// Updated: 2024-11-25

// Updated: 2024-12-05

// Updated: 2025-03-06

// Updated: 2025-03-13

// Updated: 2025-04-17

// Updated: 2025-05-14

// Updated: 2025-06-03

// Updated: 2025-06-19

// Updated: 2025-06-24

// Updated: 2025-08-26

// Updated: 2025-09-09

// Updated: 2025-10-02

// Updated: 2025-10-07

// Updated: 2025-10-24

// Updated: 2025-11-07

// Updated: 2025-11-23

// Updated: 2025-12-02

// Updated: 2026-03-11
