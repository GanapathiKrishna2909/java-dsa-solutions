package com.dsa.strings;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * LeetCode #3 - Longest Substring Without Repeating Characters
 *
 * Given string s, find the length of the longest substring without repeated characters.
 *
 * Example: "abcabcbb" → 3 ("abc")
 *          "bbbbb"    → 1 ("b")
 *          "pwwkew"   → 3 ("wke")
 */
public class LongestSubstring {

    // ─── Approach 1: Sliding Window with HashSet ──────────────────────────────
    // Time:  O(n)  — each character added and removed at most once
    // Space: O(min(n, k)) where k = charset size (26/128/256)
    public int lengthOfLongestSubstringSet(String s) {
        Set<Character> window = new HashSet<>();
        int left = 0, maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            // Shrink window until no duplicate
            while (window.contains(c)) {
                window.remove(s.charAt(left++));
            }
            window.add(c);
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }

    // ─── Approach 2: Sliding Window with HashMap (Optimal Jump) ──────────────
    // Time:  O(n) — each character processed once; left pointer jumps directly
    // Space: O(min(n, k))
    //
    // Improvement: Instead of shrinking one-by-one, jump left directly to
    // the position after the last occurrence of the duplicate.
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> lastSeen = new HashMap<>(); // char -> last index
        int left = 0, maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            // If char was seen inside current window, jump left past it
            if (lastSeen.containsKey(c) && lastSeen.get(c) >= left) {
                left = lastSeen.get(c) + 1;
            }
            lastSeen.put(c, right);
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }

    // ─── Approach 3: Array-based (ASCII optimization) ────────────────────────
    // Time:  O(n)
    // Space: O(1) — fixed 128-element array for ASCII
    public int lengthOfLongestSubstringArray(String s) {
        int[] charIndex = new int[128]; // ASCII
        java.util.Arrays.fill(charIndex, -1);
        int left = 0, maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            int idx = s.charAt(right);
            if (charIndex[idx] >= left) {
                left = charIndex[idx] + 1;
            }
            charIndex[idx] = right;
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }

    // ─── Variant: Longest Substring with at most K distinct characters ────────
    // Time: O(n), Space: O(k)
    public int lengthOfLongestSubstringKDistinct(String s, int k) {
        if (k == 0) return 0;
        Map<Character, Integer> freq = new HashMap<>();
        int left = 0, maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            freq.merge(s.charAt(right), 1, Integer::sum);
            while (freq.size() > k) {
                char leftChar = s.charAt(left++);
                freq.merge(leftChar, -1, Integer::sum);
                if (freq.get(leftChar) == 0) freq.remove(leftChar);
            }
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }
}

// Updated: 2023-07-03

// Updated: 2024-01-18

// Updated: 2024-03-15

// Updated: 2024-04-11

// Updated: 2024-05-21

// Updated: 2024-06-01

// Updated: 2024-07-13

// Updated: 2024-08-14

// Updated: 2024-09-04

// Updated: 2024-09-16

// Updated: 2024-09-26

// Updated: 2024-10-25

// Updated: 2024-11-05

// Updated: 2024-12-17

// Updated: 2025-02-04

// Updated: 2025-02-12

// Updated: 2025-03-03

// Updated: 2025-03-16

// Updated: 2025-03-19

// Updated: 2025-03-31

// Updated: 2025-04-07

// Updated: 2025-04-23

// Updated: 2025-05-16

// Updated: 2025-05-17

// Updated: 2025-06-10

// Updated: 2025-07-02

// Updated: 2025-07-03

// Updated: 2025-08-10

// Updated: 2025-08-14

// Updated: 2025-08-20

// Updated: 2025-09-22

// Updated: 2026-02-06
