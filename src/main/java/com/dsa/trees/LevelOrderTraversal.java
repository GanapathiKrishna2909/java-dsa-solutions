package com.dsa.trees;

import com.dsa.trees.BinaryTreeTraversal.TreeNode;
import java.util.*;

/**
 * LeetCode #102 - Binary Tree Level Order Traversal
 * LeetCode #103 - Zigzag Level Order Traversal
 * LeetCode #107 - Bottom-Up Level Order Traversal
 */
public class LevelOrderTraversal {

    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        while (!q.isEmpty()) {
            int size = q.size();
            List<Integer> level = new ArrayList<>();
            for (int i = 0; i < size; i++) {
                TreeNode node = q.poll();
                level.add(node.val);
                if (node.left != null) q.offer(node.left);
                if (node.right != null) q.offer(node.right);
            }
            result.add(level);
        }
        return result;
    }

    // Zigzag: alternate direction at each level
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;
        Deque<TreeNode> q = new ArrayDeque<>();
        q.offer(root);
        boolean leftToRight = true;
        while (!q.isEmpty()) {
            int size = q.size();
            LinkedList<Integer> level = new LinkedList<>();
            for (int i = 0; i < size; i++) {
                TreeNode node = q.poll();
                if (leftToRight) level.addLast(node.val);
                else level.addFirst(node.val);
                if (node.left != null) q.offer(node.left);
                if (node.right != null) q.offer(node.right);
            }
            result.add(level);
            leftToRight = !leftToRight;
        }
        return result;
    }
}

// Updated: 2023-08-21

// Updated: 2023-12-29

// Updated: 2023-12-30

// Updated: 2024-01-10

// Updated: 2024-03-26

// Updated: 2024-03-29

// Updated: 2024-06-27

// Updated: 2024-07-15

// Updated: 2024-07-30

// Updated: 2024-07-31

// Updated: 2024-08-01

// Updated: 2024-08-29

// Updated: 2024-09-16

// Updated: 2024-10-22

// Updated: 2024-11-12

// Updated: 2025-01-07

// Updated: 2025-02-10

// Updated: 2025-06-12

// Updated: 2025-06-13

// Updated: 2025-08-27

// Updated: 2025-09-24

// Updated: 2025-11-27

// Updated: 2025-12-25

// Updated: 2026-01-07

// Updated: 2026-03-11
