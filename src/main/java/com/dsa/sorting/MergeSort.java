package com.dsa.sorting;
import java.util.Arrays;

/**
 * MergeSort — Divide and Conquer
 *
 * Time:   O(n log n) — all cases (guaranteed)
 * Space:  O(n)       — auxiliary array for merging
 * Stable: Yes         — equal elements maintain original order
 *
 * Best for: Linked lists (O(1) space merge), external sorting, stable sort requirement
 */
public class MergeSort {

    // ─── Top-Down Merge Sort (Recursive) ─────────────────────────────────────
    public void mergeSort(int[] arr, int left, int right) {
        if (left >= right) return;
        int mid = left + (right - left) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }

    private void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        int[] L = new int[n1], R = new int[n2];

        System.arraycopy(arr, left, L, 0, n1);
        System.arraycopy(arr, mid + 1, R, 0, n2);

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) arr[k++] = L[i++];
            else arr[k++] = R[j++];
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    // ─── Bottom-Up Merge Sort (Iterative) ────────────────────────────────────
    // Avoids recursion overhead
    public void mergeSortIterative(int[] arr) {
        int n = arr.length;
        for (int size = 1; size < n; size *= 2) {
            for (int left = 0; left < n - size; left += 2 * size) {
                int mid = left + size - 1;
                int right = Math.min(left + 2 * size - 1, n - 1);
                merge(arr, left, mid, right);
            }
        }
    }

    // ─── Count Inversions (using Merge Sort) ─────────────────────────────────
    // An inversion is a pair (i,j) where i<j but arr[i]>arr[j]
    // Useful for measuring how sorted an array is
    public long countInversions(int[] arr, int left, int right) {
        if (left >= right) return 0;
        int mid = left + (right - left) / 2;
        long count = countInversions(arr, left, mid) + countInversions(arr, mid + 1, right);
        count += mergeCount(arr, left, mid, right);
        return count;
    }

    private long mergeCount(int[] arr, int left, int mid, int right) {
        int[] L = Arrays.copyOfRange(arr, left, mid + 1);
        int[] R = Arrays.copyOfRange(arr, mid + 1, right + 1);
        int i = 0, j = 0, k = left;
        long count = 0;
        while (i < L.length && j < R.length) {
            if (L[i] <= R[j]) arr[k++] = L[i++];
            else { count += L.length - i; arr[k++] = R[j++]; }
        }
        while (i < L.length) arr[k++] = L[i++];
        while (j < R.length) arr[k++] = R[j++];
        return count;
    }

    
        int[] copy = new int[to - from];
        System.arraycopy(arr, from, copy, 0, to - from);
        return copy;
    }


    public void sort(int[] arr) { mergeSort(arr, 0, arr.length - 1); }
}

// Updated: 2023-10-13

// Updated: 2023-11-28

// Updated: 2023-12-11

// Updated: 2023-12-24

// Updated: 2023-12-29

// Updated: 2024-02-04

// Updated: 2024-02-17

// Updated: 2024-03-13

// Updated: 2024-03-24

// Updated: 2024-04-03

// Updated: 2024-04-06

// Updated: 2024-05-10

// Updated: 2024-05-24

// Updated: 2024-06-02

// Updated: 2024-06-11

// Updated: 2024-06-23

// Updated: 2024-07-11

// Updated: 2024-10-16

// Updated: 2025-02-20

// Updated: 2025-04-08

// Updated: 2025-04-19

// Updated: 2025-04-29

// Updated: 2025-06-12

// Updated: 2025-08-07

// Updated: 2025-08-31

// Updated: 2025-12-12

// Updated: 2026-01-26

// Updated: 2026-02-03

// Updated: 2026-02-16
