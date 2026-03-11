package com.dsa.design;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode #155 - Min Stack
 *
 * Design a stack that supports push, pop, top, and retrieving the minimum in O(1).
 */
public class MinStack {

    // ─── Approach 1: Two stacks ───────────────────────────────────────────────
    // One stack for values, one for tracking minimums
    // Time: O(1) all operations, Space: O(n)
    private final Deque<Integer> stack = new ArrayDeque<>();
    private final Deque<Integer> minStack = new ArrayDeque<>();

    public void push(int val) {
        stack.push(val);
        int newMin = minStack.isEmpty() ? val : Math.min(val, minStack.peek());
        minStack.push(newMin);
    }

    public void pop() {
        stack.pop();
        minStack.pop();
    }

    public int top() { return stack.peek(); }

    public int getMin() { return minStack.peek(); }

    // ─── Approach 2: Single stack with encoded values ────────────────────────
    // Encode (value, min) pairs in a single stack as long values
    static class MinStackSingle {
        private final Deque<long[]> stack = new ArrayDeque<>();

        public void push(int val) {
            long min = stack.isEmpty() ? val : Math.min(val, stack.peek()[1]);
            stack.push(new long[]{val, min});
        }
        public void pop() { stack.pop(); }
        public int top() { return (int) stack.peek()[0]; }
        public int getMin() { return (int) stack.peek()[1]; }
    }
}

// Updated: 2023-07-14

// Updated: 2023-09-11

// Updated: 2023-10-15

// Updated: 2023-10-25

// Updated: 2023-12-18

// Updated: 2024-01-04

// Updated: 2024-02-15

// Updated: 2024-02-16

// Updated: 2024-02-28

// Updated: 2024-04-05

// Updated: 2024-08-10

// Updated: 2024-09-23

// Updated: 2024-10-26

// Updated: 2024-12-12

// Updated: 2024-12-25

// Updated: 2024-12-31

// Updated: 2025-02-19

// Updated: 2025-03-10

// Updated: 2025-03-10

// Updated: 2025-06-25

// Updated: 2025-07-05

// Updated: 2025-08-08

// Updated: 2025-08-08

// Updated: 2025-11-13

// Updated: 2025-11-25

// Updated: 2025-12-23

// Updated: 2026-01-21

// Updated: 2026-02-11

// Updated: 2026-03-11
