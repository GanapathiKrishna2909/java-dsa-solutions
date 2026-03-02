package com.dsa.trees;

import com.dsa.trees.BinaryTreeTraversal.TreeNode;
import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode #98 - Validate Binary Search Tree
 *
 * BST Property: For every node, all left descendants < node.val < all right descendants
 */
public class ValidateBST {

    // ─── Approach 1: Recursive with bounds ───────────────────────────────────
    // Time: O(n), Space: O(h)
    // Pass down valid range [min, max] for each node
    public boolean isValidBST(TreeNode root) {
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean validate(TreeNode node, long min, long max) {
        if (node == null) return true;
        if (node.val <= min || node.val >= max) return false;
        return validate(node.left, min, node.val) && validate(node.right, node.val, max);
    }

    // ─── Approach 2: Inorder traversal should be strictly increasing ──────────
    // Time: O(n), Space: O(h)
    private long prev = Long.MIN_VALUE;
    public boolean isValidBSTInorder(TreeNode root) {
        if (root == null) return true;
        if (!isValidBSTInorder(root.left)) return false;
        if (root.val <= prev) return false;
        prev = root.val;
        return isValidBSTInorder(root.right);
    }

    // ─── Approach 3: Iterative inorder ───────────────────────────────────────
    public boolean isValidBSTIterative(TreeNode root) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        long prevVal = Long.MIN_VALUE;
        TreeNode curr = root;
        while (curr != null || !stack.isEmpty()) {
            while (curr != null) { stack.push(curr); curr = curr.left; }
            curr = stack.pop();
            if (curr.val <= prevVal) return false;
            prevVal = curr.val;
            curr = curr.right;
        }
        return true;
    }
}

// Updated: 2023-07-04

// Updated: 2023-11-02

// Updated: 2023-12-30

// Updated: 2024-01-05

// Updated: 2024-03-03

// Updated: 2024-03-18

// Updated: 2024-03-23

// Updated: 2024-05-01

// Updated: 2024-05-06

// Updated: 2024-06-07

// Updated: 2024-06-29

// Updated: 2024-07-22

// Updated: 2024-09-05

// Updated: 2024-10-18

// Updated: 2024-12-22

// Updated: 2024-12-24

// Updated: 2025-01-10

// Updated: 2025-02-05

// Updated: 2025-03-10

// Updated: 2025-04-22

// Updated: 2025-06-03

// Updated: 2025-07-09

// Updated: 2025-09-26

// Updated: 2025-10-17

// Updated: 2025-11-07

// Updated: 2025-11-13

// Updated: 2025-12-16

// Updated: 2026-01-12

// Updated: 2026-03-02
