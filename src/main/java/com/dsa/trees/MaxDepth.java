package com.dsa.trees;

import com.dsa.trees.BinaryTreeTraversal.TreeNode;
import java.util.LinkedList;
import java.util.Queue;

/**
 * LeetCode #104 - Maximum Depth of Binary Tree
 * LeetCode #111 - Minimum Depth of Binary Tree
 */
public class MaxDepth {

    // ─── Max Depth: Recursive DFS ─────────────────────────────────────────────
    // Time: O(n), Space: O(h)
    public int maxDepth(TreeNode root) {
        if (root == null) return 0;
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }

    // ─── Max Depth: Iterative BFS (level count) ───────────────────────────────
    public int maxDepthBFS(TreeNode root) {
        if (root == null) return 0;
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        int depth = 0;
        while (!q.isEmpty()) {
            depth++;
            int size = q.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = q.poll();
                if (node.left != null) q.offer(node.left);
                if (node.right != null) q.offer(node.right);
            }
        }
        return depth;
    }

    // ─── Min Depth ────────────────────────────────────────────────────────────
    // Note: Min depth is to the nearest LEAF, not null child!
    public int minDepth(TreeNode root) {
        if (root == null) return 0;
        if (root.left == null && root.right == null) return 1;
        if (root.left == null) return 1 + minDepth(root.right);
        if (root.right == null) return 1 + minDepth(root.left);
        return 1 + Math.min(minDepth(root.left), minDepth(root.right));
    }
}

// Updated: 2023-06-30

// Updated: 2023-07-17

// Updated: 2023-07-26

// Updated: 2023-08-04

// Updated: 2023-09-06

// Updated: 2023-09-15

// Updated: 2023-09-19

// Updated: 2024-01-25

// Updated: 2024-01-31

// Updated: 2024-02-01

// Updated: 2024-04-17

// Updated: 2024-04-30

// Updated: 2024-06-14

// Updated: 2024-07-24

// Updated: 2024-09-05

// Updated: 2024-09-27

// Updated: 2024-10-08

// Updated: 2024-11-18

// Updated: 2024-12-11

// Updated: 2024-12-19

// Updated: 2025-02-25

// Updated: 2025-07-18

// Updated: 2025-08-04

// Updated: 2025-08-28

// Updated: 2025-09-24

// Updated: 2025-11-25

// Updated: 2025-11-28

// Updated: 2026-01-16
