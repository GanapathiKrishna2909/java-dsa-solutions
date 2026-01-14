package com.dsa.graphs;

import java.util.*;

/**
 * LeetCode #207 - Course Schedule
 * LeetCode #210 - Course Schedule II
 *
 * Determine if all courses can be finished given prerequisites (cycle detection in directed graph).
 */
public class CourseSchedule {

    // ─── Approach 1: BFS Topological Sort (Kahn's Algorithm) ─────────────────
    // Time: O(V+E), Space: O(V+E)
    // Count in-degrees; repeatedly process nodes with in-degree 0.
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        int[] inDegree = new int[numCourses];
        for (int i = 0; i < numCourses; i++) adj.add(new ArrayList<>());

        for (int[] pre : prerequisites) {
            adj.get(pre[1]).add(pre[0]);
            inDegree[pre[0]]++;
        }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) if (inDegree[i] == 0) queue.offer(i);

        int processed = 0;
        while (!queue.isEmpty()) {
            int course = queue.poll();
            processed++;
            for (int next : adj.get(course)) {
                if (--inDegree[next] == 0) queue.offer(next);
            }
        }
        return processed == numCourses;
    }

    // ─── Approach 2: DFS Cycle Detection ─────────────────────────────────────
    // Time: O(V+E), Space: O(V)
    // 0 = unvisited, 1 = in current path, 2 = fully processed
    public boolean canFinishDFS(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) adj.add(new ArrayList<>());
        for (int[] pre : prerequisites) adj.get(pre[1]).add(pre[0]);

        int[] state = new int[numCourses]; // 0=unvisited, 1=visiting, 2=done
        for (int i = 0; i < numCourses; i++) {
            if (state[i] == 0 && hasCycleDFS(i, adj, state)) return false;
        }
        return true;
    }

    private boolean hasCycleDFS(int node, List<List<Integer>> adj, int[] state) {
        state[node] = 1;
        for (int next : adj.get(node)) {
            if (state[next] == 1) return true; // back edge = cycle
            if (state[next] == 0 && hasCycleDFS(next, adj, state)) return true;
        }
        state[node] = 2;
        return false;
    }

    // Course Schedule II: return the order
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        int[] inDegree = new int[numCourses];
        for (int i = 0; i < numCourses; i++) adj.add(new ArrayList<>());
        for (int[] pre : prerequisites) { adj.get(pre[1]).add(pre[0]); inDegree[pre[0]]++; }

        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < numCourses; i++) if (inDegree[i] == 0) queue.offer(i);

        int[] order = new int[numCourses];
        int idx = 0;
        while (!queue.isEmpty()) {
            int course = queue.poll();
            order[idx++] = course;
            for (int next : adj.get(course)) if (--inDegree[next] == 0) queue.offer(next);
        }
        return idx == numCourses ? order : new int[0];
    }
}

// Updated: 2023-07-12

// Updated: 2023-09-18

// Updated: 2023-09-26

// Updated: 2023-10-11

// Updated: 2023-10-13

// Updated: 2023-10-27

// Updated: 2023-12-22

// Updated: 2023-12-29

// Updated: 2024-01-15

// Updated: 2024-01-18

// Updated: 2024-02-01

// Updated: 2024-03-06

// Updated: 2024-07-12

// Updated: 2024-09-16

// Updated: 2024-10-17

// Updated: 2024-12-10

// Updated: 2025-02-24

// Updated: 2025-03-26

// Updated: 2025-06-13

// Updated: 2025-06-18

// Updated: 2025-11-14

// Updated: 2026-01-14
