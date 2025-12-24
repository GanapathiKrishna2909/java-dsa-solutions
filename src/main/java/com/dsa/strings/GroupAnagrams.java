package com.dsa.strings;

import java.util.*;

/**
 * LeetCode #49 - Group Anagrams
 *
 * Given an array of strings, group the anagrams together.
 *
 * Example: ["eat","tea","tan","ate","nat","bat"]
 *        → [["bat"],["nat","tan"],["ate","eat","tea"]]
 */
public class GroupAnagrams {

    // ─── Approach 1: Sort each string as key ─────────────────────────────────
    // Time:  O(n * k log k) where n = number of strings, k = max string length
    // Space: O(n * k)
    public List<List<String>> groupAnagramsSort(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map.values());
    }

    // ─── Approach 2: Character frequency array as key ────────────────────────
    // Time:  O(n * k) — no sorting, just count chars
    // Space: O(n * k)
    //
    // Key insight: Build a 26-int frequency array as a canonical string key.
    // This avoids sorting and handles collisions naturally.
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        int[] count = new int[26];

        for (String s : strs) {
            Arrays.fill(count, 0);
            for (char c : s.toCharArray()) count[c - 'a']++;

            // Build key like "#1#0#0...#2" for uniqueness
            StringBuilder sb = new StringBuilder();
            for (int n : count) sb.append('#').append(n);
            String key = sb.toString();

            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map.values());
    }

    // ─── Approach 3: Prime product hash ──────────────────────────────────────
    // Time:  O(n * k)
    // Space: O(n)
    // WARNING: May overflow for very long strings — use with caution in production
    public List<List<String>> groupAnagramsPrime(String[] strs) {
        int[] primes = {2,3,5,7,11,13,17,19,23,29,31,37,41,43,47,53,59,61,67,71,73,79,83,89,97,101};
        Map<Long, List<String>> map = new HashMap<>();

        for (String s : strs) {
            long key = 1;
            for (char c : s.toCharArray()) key *= primes[c - 'a'];
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map.values());
    }
}

// Updated: 2023-07-27

// Updated: 2023-08-30

// Updated: 2023-09-04

// Updated: 2023-10-14

// Updated: 2023-10-23

// Updated: 2023-12-15

// Updated: 2023-12-19

// Updated: 2024-01-05

// Updated: 2024-01-29

// Updated: 2024-02-20

// Updated: 2024-03-18

// Updated: 2024-06-03

// Updated: 2024-09-18

// Updated: 2024-09-23

// Updated: 2024-09-27

// Updated: 2024-11-22

// Updated: 2025-01-11

// Updated: 2025-01-24

// Updated: 2025-01-29

// Updated: 2025-07-28

// Updated: 2025-09-26

// Updated: 2025-10-01

// Updated: 2025-10-27

// Updated: 2025-11-06

// Updated: 2025-11-28

// Updated: 2025-12-24
