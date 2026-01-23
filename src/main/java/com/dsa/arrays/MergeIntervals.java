package com.dsa.arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode #56 - Merge Intervals
 *
 * Given an array of intervals [[start,end]], merge all overlapping intervals
 * and return the non-overlapping result.
 *
 * Example: [[1,3],[2,6],[8,10],[15,18]] → [[1,6],[8,10],[15,18]]
 */
public class MergeIntervals {

    // ─── Approach 1: Sort then Merge (Optimal) ────────────────────────────────
    // Time:  O(n log n) — sorting dominates
    // Space: O(n)        — output array
    //
    // Algorithm:
    //   1. Sort by start time
    //   2. Walk through intervals; if current overlaps with last in result, merge.
    //      Overlap condition: current.start <= last.end
    public int[][] merge(int[][] intervals) {
        if (intervals == null || intervals.length <= 1) return intervals;

        // Sort by start time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        List<int[]> merged = new ArrayList<>();
        int[] current = intervals[0];

        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] <= current[1]) {
                // Overlapping: extend end if necessary
                current[1] = Math.max(current[1], intervals[i][1]);
            } else {
                // Non-overlapping: save current and move to next
                merged.add(current);
                current = intervals[i];
            }
        }
        merged.add(current);

        return merged.toArray(new int[0][]);
    }

    // ─── Approach 2: Insert a new interval into sorted list ───────────────────
    // Time:  O(n) for already-sorted input
    // Space: O(n)
    //
    // Useful for LeetCode #57 (Insert Interval) variant.
    public int[][] insertInterval(int[][] intervals, int[] newInterval) {
        List<int[]> result = new ArrayList<>();
        int i = 0;
        int n = intervals.length;

        // Add all intervals that come before new interval
        while (i < n && intervals[i][1] < newInterval[0]) {
            result.add(intervals[i++]);
        }

        // Merge overlapping intervals with newInterval
        while (i < n && intervals[i][0] <= newInterval[1]) {
            newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
            newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
            i++;
        }
        result.add(newInterval);

        // Add remaining intervals
        while (i < n) {
            result.add(intervals[i++]);
        }

        return result.toArray(new int[0][]);
    }
}

// Updated: 2023-07-22

// Updated: 2023-08-28

// Updated: 2023-08-30

// Updated: 2023-09-28

// Updated: 2023-10-22

// Updated: 2023-11-04

// Updated: 2024-03-22

// Updated: 2024-07-13

// Updated: 2024-07-24

// Updated: 2024-09-04

// Updated: 2024-10-25

// Updated: 2024-12-18

// Updated: 2024-12-27

// Updated: 2025-02-27

// Updated: 2025-02-27

// Updated: 2025-05-14

// Updated: 2025-07-01

// Updated: 2025-07-15

// Updated: 2025-08-21

// Updated: 2025-08-22

// Updated: 2025-09-18

// Updated: 2025-09-18

// Updated: 2025-09-22

// Updated: 2025-10-22

// Updated: 2025-11-03

// Updated: 2025-12-05

// Updated: 2025-12-09

// Updated: 2025-12-23

// Updated: 2026-01-08

// Updated: 2026-01-23
