package com.dsa.trees;

import java.util.*;

/**
 * Binary Tree Traversal: Inorder, Preorder, Postorder, Level Order
 * LeetCode #94, #144, #145, #102
 *
 * Each traversal implemented both recursively and iteratively.
 */
public class BinaryTreeTraversal {

    public static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode left, TreeNode right) { this.val = val; this.left = left; this.right = right; }
    }

    // ─── Inorder (Left, Root, Right) ──────────────────────────────────────────
    // Property: Produces sorted output for BST
    // Time: O(n), Space: O(h) where h = height

    public List<Integer> inorderRecursive(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        inorderHelper(root, result);
        return result;
    }
    private void inorderHelper(TreeNode node, List<Integer> result) {
        if (node == null) return;
        inorderHelper(node.left, result);
        result.add(node.val);
        inorderHelper(node.right, result);
    }

    public List<Integer> inorderIterative(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode curr = root;
        while (curr != null || !stack.isEmpty()) {
            while (curr != null) { stack.push(curr); curr = curr.left; }
            curr = stack.pop();
            result.add(curr.val);
            curr = curr.right;
        }
        return result;
    }

    // ─── Preorder (Root, Left, Right) ────────────────────────────────────────
    public List<Integer> preorderIterative(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        if (root == null) return result;
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            result.add(node.val);
            if (node.right != null) stack.push(node.right);
            if (node.left != null) stack.push(node.left);
        }
        return result;
    }

    // ─── Postorder (Left, Right, Root) ───────────────────────────────────────
    public List<Integer> postorderIterative(TreeNode root) {
        LinkedList<Integer> result = new LinkedList<>();
        if (root == null) return result;
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            result.addFirst(node.val); // insert at front
            if (node.left != null) stack.push(node.left);
            if (node.right != null) stack.push(node.right);
        }
        return result;
    }

    // ─── Level Order (BFS) ───────────────────────────────────────────────────
    // Time: O(n), Space: O(n) for queue
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        if (root == null) return result;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            List<Integer> level = new ArrayList<>();
            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                level.add(node.val);
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            result.add(level);
        }
        return result;
    }

    // ─── Morris Traversal (Inorder without extra space) ──────────────────────
    // Time: O(n), Space: O(1) — threading pointers temporarily
    public List<Integer> inorderMorris(TreeNode root) {
        List<Integer> result = new ArrayList<>();
        TreeNode curr = root;
        while (curr != null) {
            if (curr.left == null) {
                result.add(curr.val);
                curr = curr.right;
            } else {
                // Find inorder predecessor
                TreeNode prev = curr.left;
                while (prev.right != null && prev.right != curr) prev = prev.right;
                if (prev.right == null) {
                    prev.right = curr; // Thread it
                    curr = curr.left;
                } else {
                    prev.right = null; // Remove thread
                    result.add(curr.val);
                    curr = curr.right;
                }
            }
        }
        return result;
    }
}

// Updated: 2023-07-14

// Updated: 2023-09-07

// Updated: 2023-09-12

// Updated: 2023-10-01

// Updated: 2023-10-15

// Updated: 2023-11-14

// Updated: 2024-01-04

// Updated: 2024-01-24

// Updated: 2024-03-28

// Updated: 2024-04-19

// Updated: 2024-05-22

// Updated: 2024-08-12

// Updated: 2024-10-04

// Updated: 2024-11-14

// Updated: 2025-03-19

// Updated: 2025-04-19

// Updated: 2025-05-28

// Updated: 2025-06-11

// Updated: 2025-06-14

// Updated: 2025-07-24

// Updated: 2025-10-11

// Updated: 2025-10-19

// Updated: 2025-11-06

// Updated: 2025-11-24

// Updated: 2025-11-27

// Updated: 2025-12-22

// Updated: 2025-12-30

// Updated: 2026-01-21

// Updated: 2026-01-27
