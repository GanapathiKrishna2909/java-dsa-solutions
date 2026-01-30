package com.dsa.strings;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Map;

/**
 * LeetCode #20 - Valid Parentheses
 *
 * Given a string s containing '(', ')', '{', '}', '[', ']',
 * determine if the input string is valid.
 *
 * Rules:
 *   1. Open brackets must be closed by the same type.
 *   2. Open brackets must be closed in the correct order.
 *   3. Every close bracket has a corresponding open bracket.
 */
public class ValidParentheses {

    // ─── Approach 1: Stack (Optimal) ─────────────────────────────────────────
    // Time:  O(n) — single pass
    // Space: O(n) — stack in worst case (all opening brackets)
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        Map<Character, Character> matching = Map.of(')', '(', '}', '{', ']', '[');

        for (char c : s.toCharArray()) {
            if (matching.containsValue(c)) {
                // It's an opening bracket — push to stack
                stack.push(c);
            } else {
                // It's a closing bracket — must match stack top
                if (stack.isEmpty() || stack.pop() != matching.get(c)) {
                    return false;
                }
            }
        }
        return stack.isEmpty(); // All opened brackets must be closed
    }

    // ─── Approach 2: Counter (only for single bracket type) ──────────────────
    // Time:  O(n), Space: O(1)
    // Note: Works only for '(' and ')' — not general solution
    public boolean isValidSingleType(String s) {
        int count = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') count++;
            else if (c == ')') count--;
            if (count < 0) return false; // more closing than opening
        }
        return count == 0;
    }

    // ─── Variant: Minimum insertions to make valid ────────────────────────────
    // LeetCode #1614 - Minimum Insertions to Balance Parentheses
    // ')' requires one '(' before, and each ')' closes two '))'
    public int minInsertions(String s) {
        int openNeeded = 0;  // number of '(' needed
        int closeNeeded = 0; // number of ')' needed

        for (char c : s.toCharArray()) {
            if (c == '(') {
                closeNeeded += 2;
                if (closeNeeded % 2 == 1) {
                    openNeeded++;
                    closeNeeded--;
                }
            } else {
                closeNeeded--;
                if (closeNeeded < 0) {
                    openNeeded++;
                    closeNeeded += 1; // we added a '(' so need 1 more ')'
                }
            }
        }
        return openNeeded + closeNeeded;
    }
}

// Updated: 2023-10-06

// Updated: 2024-03-02

// Updated: 2024-03-05

// Updated: 2024-04-24

// Updated: 2024-04-29

// Updated: 2024-05-23

// Updated: 2024-06-14

// Updated: 2024-07-16

// Updated: 2024-07-18

// Updated: 2024-07-23

// Updated: 2024-09-23

// Updated: 2024-11-24

// Updated: 2024-12-26

// Updated: 2025-01-06

// Updated: 2025-01-07

// Updated: 2025-03-23

// Updated: 2025-04-08

// Updated: 2025-05-23

// Updated: 2025-05-28

// Updated: 2025-09-20

// Updated: 2025-10-14

// Updated: 2025-12-18

// Updated: 2026-01-30
