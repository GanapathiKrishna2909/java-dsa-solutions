package com.dsa.trees;

import com.dsa.trees.BinaryTreeTraversal.TreeNode;

/**
 * LeetCode #236 - Lowest Common Ancestor of a Binary Tree
 * LeetCode #235 - Lowest Common Ancestor of a BST
 */
public class LowestCommonAncestor {

    // ─── General Binary Tree: Recursive ──────────────────────────────────────
    // Time: O(n), Space: O(h)
    // Key: If both p and q are found in different subtrees → current node is LCA
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) return root;
        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);
        if (left != null && right != null) return root; // found in both subtrees
        return left != null ? left : right;
    }

    // ─── BST-specific: Use BST property to navigate ───────────────────────────
    // Time: O(h), Space: O(1) for iterative
    public TreeNode lcaOfBST(TreeNode root, TreeNode p, TreeNode q) {
        while (root != null) {
            if (p.val < root.val && q.val < root.val) root = root.left;
            else if (p.val > root.val && q.val > root.val) root = root.right;
            else return root; // split point = LCA
        }
        return null;
    }
}

// Updated: 2023-09-22

// Updated: 2024-02-02

// Updated: 2024-02-15

// Updated: 2024-03-01

// Updated: 2024-05-25

// Updated: 2024-05-31

// Updated: 2024-06-05

// Updated: 2024-06-07

// Updated: 2024-08-06

// Updated: 2024-09-10

// Updated: 2024-10-03

// Updated: 2024-10-07

// Updated: 2024-10-22

// Updated: 2024-11-18

// Updated: 2024-12-04

// Updated: 2024-12-05

// Updated: 2024-12-14

// Updated: 2025-01-02

// Updated: 2025-02-27

// Updated: 2025-03-02

// Updated: 2025-03-17

// Updated: 2025-06-20

// Updated: 2025-07-18

// Updated: 2025-07-22

// Updated: 2025-07-25

// Updated: 2025-08-01

// Updated: 2025-10-24

// Updated: 2025-12-04

// Updated: 2025-12-12

// Updated: 2025-12-26

// Updated: 2026-02-13

// Updated: 2026-02-22

// Updated: 2026-02-25
