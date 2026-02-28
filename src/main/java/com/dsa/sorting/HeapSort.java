package com.dsa.sorting;

/**
 * HeapSort — Selection sort using a max-heap
 *
 * Time:   O(n log n) — all cases
 * Space:  O(1)        — in-place (heapification is in-place)
 * Stable: No
 *
 * Best for: When worst-case O(n log n) AND O(1) space is required.
 */
public class HeapSort {

    // ─── Standard Heap Sort ───────────────────────────────────────────────────
    // Phase 1: Build max-heap in O(n) using Floyd's algorithm
    // Phase 2: Repeatedly extract max and place at end in O(n log n)
    public void heapSort(int[] arr) {
        int n = arr.length;

        // Build max-heap: start from last non-leaf node and heapify down
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapifyDown(arr, n, i);
        }

        // Extract max one by one
        for (int i = n - 1; i > 0; i--) {
            swap(arr, 0, i);         // Move root (max) to end
            heapifyDown(arr, i, 0);  // Restore heap property for reduced heap
        }
    }

    // Heapify subtree rooted at index i (heap size = n)
    // Ensures arr[i] is in correct max-heap position
    private void heapifyDown(int[] arr, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left] > arr[largest]) largest = left;
        if (right < n && arr[right] > arr[largest]) largest = right;

        if (largest != i) {
            swap(arr, i, largest);
            heapifyDown(arr, n, largest); // Recursively fix affected subtree
        }
    }

    // ─── K Largest Elements using Min-Heap ───────────────────────────────────
    // Time: O(n log k), Space: O(k)
    public int[] kLargest(int[] arr, int k) {
        java.util.PriorityQueue<Integer> minHeap = new java.util.PriorityQueue<>();
        for (int num : arr) {
            minHeap.offer(num);
            if (minHeap.size() > k) minHeap.poll();
        }
        return minHeap.stream().mapToInt(Integer::intValue).toArray();
    }

    // ─── K-th Largest Element ─────────────────────────────────────────────────
    // Time: O(n log k), Space: O(k)
    public int kthLargest(int[] arr, int k) {
        java.util.PriorityQueue<Integer> minHeap = new java.util.PriorityQueue<>();
        for (int num : arr) {
            minHeap.offer(num);
            if (minHeap.size() > k) minHeap.poll();
        }
        return minHeap.peek();
    }

    private void swap(int[] arr, int i, int j) {
        int t = arr[i]; arr[i] = arr[j]; arr[j] = t;
    }

    public void sort(int[] arr) { heapSort(arr); }
}

// Updated: 2023-07-07

// Updated: 2023-07-11

// Updated: 2023-07-24

// Updated: 2023-08-30

// Updated: 2023-10-19

// Updated: 2024-01-28

// Updated: 2024-03-12

// Updated: 2024-03-14

// Updated: 2024-03-20

// Updated: 2024-04-19

// Updated: 2024-04-28

// Updated: 2024-05-06

// Updated: 2024-07-18

// Updated: 2024-07-23

// Updated: 2024-08-29

// Updated: 2024-09-04

// Updated: 2024-09-20

// Updated: 2025-04-23

// Updated: 2025-08-04

// Updated: 2025-08-10

// Updated: 2025-10-08

// Updated: 2025-10-28

// Updated: 2025-11-28

// Updated: 2025-12-01

// Updated: 2026-01-28

// Updated: 2026-02-28
