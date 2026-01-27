package com.dsa.sorting;

import java.util.Random;

/**
 * QuickSort — Divide and Conquer, in-place sorting
 *
 * Average Time: O(n log n), Worst: O(n²) (already sorted with naive pivot)
 * Space:        O(log n) average for call stack
 * Stable:       No
 * In-place:     Yes
 *
 * Best for: General-purpose sorting, cache-friendly (good locality of reference)
 */
public class QuickSort {

    private static final Random RAND = new Random();

    // ─── Standard QuickSort (Lomuto partition) ────────────────────────────────
    public void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pivotIdx = partition(arr, low, high);
            quickSort(arr, low, pivotIdx - 1);
            quickSort(arr, pivotIdx + 1, high);
        }
    }

    // Lomuto partition: pivot = last element
    // Places pivot in correct position; smaller on left, larger on right
    private int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1; // boundary of smaller elements

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    // ─── Randomized QuickSort ─────────────────────────────────────────────────
    // Avoids O(n²) worst case by randomizing pivot selection
    public void quickSortRandom(int[] arr, int low, int high) {
        if (low < high) {
            // Swap random element with last element, then use standard partition
            int randIdx = low + RAND.nextInt(high - low + 1);
            swap(arr, randIdx, high);
            int pivotIdx = partition(arr, low, high);
            quickSortRandom(arr, low, pivotIdx - 1);
            quickSortRandom(arr, pivotIdx + 1, high);
        }
    }

    // ─── Dutch National Flag (3-way partition) ────────────────────────────────
    // Handles duplicates efficiently — equal elements are placed in middle
    // Time: O(n log n) average, O(n) for arrays with few unique values
    public void quickSort3Way(int[] arr, int low, int high) {
        if (low >= high) return;
        int lt = low, gt = high, i = low + 1;
        int pivot = arr[low];

        while (i <= gt) {
            if (arr[i] < pivot) swap(arr, lt++, i++);
            else if (arr[i] > pivot) swap(arr, i, gt--);
            else i++;
        }
        // arr[low..lt-1] < pivot, arr[lt..gt] == pivot, arr[gt+1..high] > pivot
        quickSort3Way(arr, low, lt - 1);
        quickSort3Way(arr, gt + 1, high);
    }

    // ─── Iterative QuickSort ──────────────────────────────────────────────────
    // Uses explicit stack to avoid recursion stack overflow on large inputs
    public void quickSortIterative(int[] arr) {
        java.util.Deque<int[]> stack = new java.util.ArrayDeque<>();
        stack.push(new int[]{0, arr.length - 1});

        while (!stack.isEmpty()) {
            int[] bounds = stack.pop();
            int low = bounds[0], high = bounds[1];
            if (low < high) {
                int pivotIdx = partition(arr, low, high);
                stack.push(new int[]{low, pivotIdx - 1});
                stack.push(new int[]{pivotIdx + 1, high});
            }
        }
    }

    private void swap(int[] arr, int i, int j) {
        int t = arr[i]; arr[i] = arr[j]; arr[j] = t;
    }

    public void sort(int[] arr) { quickSort(arr, 0, arr.length - 1); }
}

// Updated: 2023-07-05

// Updated: 2023-07-07

// Updated: 2023-09-08

// Updated: 2023-10-29

// Updated: 2023-12-18

// Updated: 2023-12-22

// Updated: 2024-02-02

// Updated: 2024-02-15

// Updated: 2024-02-21

// Updated: 2024-02-26

// Updated: 2024-03-05

// Updated: 2024-03-20

// Updated: 2024-04-01

// Updated: 2024-06-01

// Updated: 2024-10-03

// Updated: 2024-10-26

// Updated: 2024-11-04

// Updated: 2024-11-13

// Updated: 2025-01-29

// Updated: 2025-02-19

// Updated: 2025-04-07

// Updated: 2025-06-16

// Updated: 2025-08-14

// Updated: 2025-11-24

// Updated: 2025-12-28

// Updated: 2026-01-27
