package com.dsa.graphs;

import java.util.*;

/**
 * Graph BFS Traversal
 * Applications: Shortest path (unweighted), level-order processing, bipartite check
 */
public class BFSTraversal {

    // Standard BFS on adjacency list — returns visit order
    // Time: O(V+E), Space: O(V)
    public List<Integer> bfs(Map<Integer, List<Integer>> graph, int start) {
        List<Integer> order = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();

        queue.offer(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int neighbor : graph.getOrDefault(node, Collections.emptyList())) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.offer(neighbor);
                }
            }
        }
        return order;
    }

    // Shortest path between two nodes in unweighted graph
    // Returns -1 if not reachable
    public int shortestPath(Map<Integer, List<Integer>> graph, int src, int dest) {
        if (src == dest) return 0;
        Set<Integer> visited = new HashSet<>();
        Queue<int[]> queue = new LinkedList<>(); // {node, distance}
        queue.offer(new int[]{src, 0});
        visited.add(src);

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            for (int neighbor : graph.getOrDefault(curr[0], Collections.emptyList())) {
                if (neighbor == dest) return curr[1] + 1;
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.offer(new int[]{neighbor, curr[1] + 1});
                }
            }
        }
        return -1;
    }

    // Check if graph is bipartite using 2-coloring via BFS
    // Time: O(V+E), Space: O(V)
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n]; // 0=uncolored, 1=red, -1=blue
        for (int i = 0; i < n; i++) {
            if (color[i] != 0) continue;
            Queue<Integer> queue = new LinkedList<>();
            queue.offer(i);
            color[i] = 1;
            while (!queue.isEmpty()) {
                int node = queue.poll();
                for (int neighbor : graph[node]) {
                    if (color[neighbor] == 0) {
                        color[neighbor] = -color[node];
                        queue.offer(neighbor);
                    } else if (color[neighbor] == color[node]) {
                        return false; // same color = not bipartite
                    }
                }
            }
        }
        return true;
    }
}

// Updated: 2023-07-03

// Updated: 2023-08-10

// Updated: 2023-08-11

// Updated: 2023-10-25

// Updated: 2023-10-31

// Updated: 2023-11-16

// Updated: 2024-01-12

// Updated: 2024-02-26

// Updated: 2024-03-21

// Updated: 2024-06-18

// Updated: 2024-07-04

// Updated: 2024-08-15

// Updated: 2024-08-15

// Updated: 2024-09-02

// Updated: 2024-09-20

// Updated: 2024-11-01

// Updated: 2025-03-23

// Updated: 2025-05-18

// Updated: 2025-05-22

// Updated: 2025-06-12

// Updated: 2025-06-18

// Updated: 2025-06-29

// Updated: 2025-07-01

// Updated: 2025-07-04

// Updated: 2025-07-08

// Updated: 2025-07-31

// Updated: 2025-08-20

// Updated: 2025-08-22

// Updated: 2025-11-05

// Updated: 2025-12-25
