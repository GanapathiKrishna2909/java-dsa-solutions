package com.dsa.design;

import java.util.PriorityQueue;

/**
 * LeetCode #295 - Find Median from Data Stream
 *
 * Design a data structure that supports:
 *   - addNum(int num): adds a number to the stream
 *   - findMedian(): returns the median of all numbers added so far
 *
 * Time:  O(log n) for addNum, O(1) for findMedian
 * Space: O(n)
 *
 * Solution: Two heaps
 *   - maxHeap (lower half): max-heap of smaller half
 *   - minHeap (upper half): min-heap of larger half
 *   Maintain size property: maxHeap.size() == minHeap.size() OR maxHeap.size() == minHeap.size() + 1
 */
public class MedianFinder {

    private final PriorityQueue<Integer> maxHeap; // lower half, max at top
    private final PriorityQueue<Integer> minHeap; // upper half, min at top

    public MedianFinder() {
        maxHeap = new PriorityQueue<>((a, b) -> b - a); // reverse order = max-heap
        minHeap = new PriorityQueue<>();                  // natural order = min-heap
    }

    public void addNum(int num) {
        // Always add to maxHeap first
        maxHeap.offer(num);

        // Balance: top of maxHeap should be <= top of minHeap
        if (!minHeap.isEmpty() && maxHeap.peek() > minHeap.peek()) {
            minHeap.offer(maxHeap.poll());
        }

        // Size balance: maxHeap can have at most 1 extra element
        if (maxHeap.size() > minHeap.size() + 1) {
            minHeap.offer(maxHeap.poll());
        } else if (minHeap.size() > maxHeap.size()) {
            maxHeap.offer(minHeap.poll());
        }
    }

    public double findMedian() {
        if (maxHeap.size() > minHeap.size()) return maxHeap.peek();
        return (maxHeap.peek() + minHeap.peek()) / 2.0;
    }
}

// Updated: 2023-07-20

// Updated: 2023-07-24

// Updated: 2023-11-01

// Updated: 2024-01-27

// Updated: 2024-01-30

// Updated: 2024-02-12

// Updated: 2024-02-27

// Updated: 2024-04-16

// Updated: 2024-04-19

// Updated: 2024-06-11

// Updated: 2024-06-14

// Updated: 2024-07-04

// Updated: 2024-07-10

// Updated: 2024-08-21

// Updated: 2024-09-11

// Updated: 2024-10-04

// Updated: 2024-10-07

// Updated: 2024-12-27

// Updated: 2025-07-16

// Updated: 2025-07-27

// Updated: 2025-08-19

// Updated: 2025-10-03

// Updated: 2025-10-07

// Updated: 2025-11-18

// Updated: 2025-11-20

// Updated: 2025-12-01

// Updated: 2025-12-19

// Updated: 2026-01-28
