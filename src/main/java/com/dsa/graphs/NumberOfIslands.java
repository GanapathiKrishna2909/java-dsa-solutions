package com.dsa.graphs;

/**
 * LeetCode #200 - Number of Islands
 *
 * Given a 2D grid of '1' (land) and '0' (water), count the number of islands.
 * An island is surrounded by water and formed by connecting adjacent lands horizontally/vertically.
 *
 * Example: [["1","1","0"],["0","1","0"],["0","0","1"]] → 2
 */
public class NumberOfIslands {

    private static final int[][] DIRS = {{0,1},{0,-1},{1,0},{-1,0}};

    // ─── Approach 1: DFS flood fill ───────────────────────────────────────────
    // Time:  O(m × n) — each cell visited at most once
    // Space: O(m × n) — recursion stack in worst case
    public int numIslandsDFS(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int count = 0;
        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == '1') {
                    count++;
                    dfs(grid, r, c);
                }
            }
        }
        return count;
    }

    private void dfs(char[][] grid, int r, int c) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length || grid[r][c] != '1') return;
        grid[r][c] = '0'; // Mark as visited
        for (int[] dir : DIRS) dfs(grid, r + dir[0], c + dir[1]);
    }

    // ─── Approach 2: BFS ──────────────────────────────────────────────────────
    // Time: O(m × n), Space: O(min(m, n)) for queue
    public int numIslandsBFS(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int rows = grid.length, cols = grid[0].length;
        int count = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1') {
                    count++;
                    java.util.Queue<int[]> queue = new java.util.LinkedList<>();
                    queue.offer(new int[]{r, c});
                    grid[r][c] = '0';
                    while (!queue.isEmpty()) {
                        int[] cell = queue.poll();
                        for (int[] dir : DIRS) {
                            int nr = cell[0] + dir[0], nc = cell[1] + dir[1];
                            if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == '1') {
                                grid[nr][nc] = '0';
                                queue.offer(new int[]{nr, nc});
                            }
                        }
                    }
                }
            }
        }
        return count;
    }

    // ─── Approach 3: Union-Find ───────────────────────────────────────────────
    // Time: O(m × n × α(m×n)) ≈ O(m × n), Space: O(m × n)
    public int numIslandsUnionFind(char[][] grid) {
        if (grid == null || grid.length == 0) return 0;
        int rows = grid.length, cols = grid[0].length;
        int[] parent = new int[rows * cols];
        int[] rank = new int[rows * cols];
        int[] count = {0};

        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++)
                if (grid[r][c] == '1') {
                    parent[r * cols + c] = r * cols + c;
                    count[0]++;
                }

        java.util.function.Function<Integer, Integer> find = null;
        // Use iterative path compression
        int[][] finalParent = {parent};
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1') {
                    grid[r][c] = '0';
                    int[][] neighbors = {{r-1,c},{r+1,c},{r,c-1},{r,c+1}};
                    for (int[] nb : neighbors) {
                        int nr = nb[0], nc = nb[1];
                        if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] == '1') {
                            // union
                            int rootA = r * cols + c, rootB = nr * cols + nc;
                            while (parent[rootA] != rootA) rootA = parent[rootA] = parent[parent[rootA]];
                            while (parent[rootB] != rootB) rootB = parent[rootB] = parent[parent[rootB]];
                            if (rootA != rootB) {
                                if (rank[rootA] < rank[rootB]) { int t = rootA; rootA = rootB; rootB = t; }
                                parent[rootB] = rootA;
                                if (rank[rootA] == rank[rootB]) rank[rootA]++;
                                count[0]--;
                            }
                        }
                    }
                }
            }
        }
        return count[0];
    }

    public int numIslands(char[][] grid) {
        return numIslandsDFS(grid);
    }
}

// Updated: 2023-07-06

// Updated: 2023-07-20

// Updated: 2024-01-05

// Updated: 2024-04-03

// Updated: 2024-06-21

// Updated: 2024-09-27

// Updated: 2024-10-01

// Updated: 2024-11-21

// Updated: 2024-12-06

// Updated: 2025-01-17

// Updated: 2025-02-13

// Updated: 2025-04-16

// Updated: 2025-04-18

// Updated: 2025-07-06

// Updated: 2025-08-01

// Updated: 2025-08-26

// Updated: 2025-10-09

// Updated: 2025-10-15

// Updated: 2025-10-31

// Updated: 2025-11-01

// Updated: 2025-12-29

// Updated: 2026-01-01

// Updated: 2026-01-15

// Updated: 2026-01-16

// Updated: 2026-02-09

// Updated: 2026-03-10
