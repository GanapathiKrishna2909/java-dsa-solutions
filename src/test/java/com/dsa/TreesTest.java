package com.dsa;

import com.dsa.trees.*;
import com.dsa.trees.BinaryTreeTraversal.TreeNode;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Arrays;

public class TreesTest {

    private TreeNode buildTree(Integer[] arr) {
        if (arr == null || arr.length == 0 || arr[0] == null) return null;
        TreeNode root = new TreeNode(arr[0]);
        java.util.Queue<TreeNode> q = new java.util.LinkedList<>();
        q.offer(root);
        int i = 1;
        while (!q.isEmpty() && i < arr.length) {
            TreeNode node = q.poll();
            if (i < arr.length && arr[i] != null) { node.left = new TreeNode(arr[i]); q.offer(node.left); } i++;
            if (i < arr.length && arr[i] != null) { node.right = new TreeNode(arr[i]); q.offer(node.right); } i++;
        }
        return root;
    }

    @Test void inorderTraversal() {
        TreeNode root = buildTree(new Integer[]{1, null, 2, 3});
        BinaryTreeTraversal bt = new BinaryTreeTraversal();
        assertEquals(Arrays.asList(1, 3, 2), bt.inorderRecursive(root));
        assertEquals(Arrays.asList(1, 3, 2), bt.inorderIterative(root));
    }

    @Test void validateBST() {
        ValidateBST v = new ValidateBST();
        TreeNode valid = buildTree(new Integer[]{2, 1, 3});
        assertTrue(v.isValidBST(valid));
        TreeNode invalid = buildTree(new Integer[]{5, 1, 4, null, null, 3, 6});
        assertFalse(v.isValidBST(invalid));
    }

    @Test void maxDepth() {
        MaxDepth md = new MaxDepth();
        assertEquals(3, md.maxDepth(buildTree(new Integer[]{3, 9, 20, null, null, 15, 7})));
        assertEquals(1, md.maxDepth(buildTree(new Integer[]{1})));
        assertEquals(0, md.maxDepth(null));
    }
}

// Updated: 2023-07-24

// Updated: 2023-09-04

// Updated: 2023-10-26

// Updated: 2023-10-29

// Updated: 2023-11-30

// Updated: 2024-02-09

// Updated: 2024-02-16

// Updated: 2024-02-29

// Updated: 2024-03-27

// Updated: 2024-04-12

// Updated: 2024-05-10

// Updated: 2024-06-13

// Updated: 2024-07-24

// Updated: 2024-08-05

// Updated: 2024-08-06

// Updated: 2024-09-05

// Updated: 2024-09-26

// Updated: 2024-10-17

// Updated: 2024-10-31

// Updated: 2024-11-04

// Updated: 2024-11-08

// Updated: 2025-05-27

// Updated: 2025-06-09

// Updated: 2025-06-16

// Updated: 2025-08-07

// Updated: 2025-09-05

// Updated: 2025-11-17

// Updated: 2025-12-04

// Updated: 2025-12-21

// Updated: 2025-12-26

// Updated: 2026-02-10
