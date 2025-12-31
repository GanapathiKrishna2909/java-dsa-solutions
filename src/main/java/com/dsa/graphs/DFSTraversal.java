package com.dsa.graphs;

import java.util.*;

/**
 * Graph DFS Traversal
 * Applications: Cycle detection, topological sort, connected components, path finding
 */
public class DFSTraversal {

    // Recursive DFS
    // Time: O(V+E), Space: O(V) for visited set + O(h) call stack
    public List<Integer> dfsRecursive(Map<Integer, List<Integer>> graph, int start) {
        List<Integer> order = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();
        dfsHelper(graph, start, visited, order);
        return order;
    }

    private void dfsHelper(Map<Integer, List<Integer>> graph, int node, Set<Integer> visited, List<Integer> order) {
        visited.add(node);
        order.add(node);
        for (int neighbor : graph.getOrDefault(node, Collections.emptyList())) {
            if (!visited.contains(neighbor)) dfsHelper(graph, neighbor, visited, order);
        }
    }

    // Iterative DFS
    public List<Integer> dfsIterative(Map<Integer, List<Integer>> graph, int start) {
        List<Integer> order = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);
        while (!stack.isEmpty()) {
            int node = stack.pop();
            if (visited.contains(node)) continue;
            visited.add(node);
            order.add(node);
            List<Integer> neighbors = graph.getOrDefault(node, Collections.emptyList());
            for (int i = neighbors.size() - 1; i >= 0; i--) {
                if (!visited.contains(neighbors.get(i))) stack.push(neighbors.get(i));
            }
        }
        return order;
    }

    // Count connected components
    public int countComponents(int n, int[][] edges) {
        Map<Integer, List<Integer>> graph = new HashMap<>();
        for (int i = 0; i < n; i++) graph.put(i, new ArrayList<>());
        for (int[] e : edges) { graph.get(e[0]).add(e[1]); graph.get(e[1]).add(e[0]); }

        boolean[] visited = new boolean[n];
        int components = 0;
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                components++;
                dfsVisit(graph, i, visited);
            }
        }
        return components;
    }

    private void dfsVisit(Map<Integer, List<Integer>> graph, int node, boolean[] visited) {
        visited[node] = true;
        for (int neighbor : graph.get(node)) if (!visited[neighbor]) dfsVisit(graph, neighbor, visited);
    }
}

// Updated: 2023-07-03

// Updated: 2023-07-06

// Updated: 2023-07-14

// Updated: 2023-08-18

// Updated: 2023-08-24

// Updated: 2023-09-25

// Updated: 2023-10-12

// Updated: 2024-01-03

// Updated: 2024-01-19

// Updated: 2024-02-04

// Updated: 2024-03-11

// Updated: 2024-03-29

// Updated: 2024-05-05

// Updated: 2024-06-18

// Updated: 2024-07-22

// Updated: 2024-09-20

// Updated: 2024-11-10

// Updated: 2024-12-23

// Updated: 2024-12-25

// Updated: 2025-01-06

// Updated: 2025-01-20

// Updated: 2025-02-01

// Updated: 2025-03-03

// Updated: 2025-04-15

// Updated: 2025-05-26

// Updated: 2025-06-02

// Updated: 2025-06-22

// Updated: 2025-07-31

// Updated: 2025-08-31

// Updated: 2025-09-05

// Updated: 2025-11-07

// Updated: 2025-12-24

// Updated: 2025-12-31
