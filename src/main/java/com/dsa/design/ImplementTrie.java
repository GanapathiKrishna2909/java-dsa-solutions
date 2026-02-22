package com.dsa.design;

/**
 * LeetCode #208 - Implement Trie (Prefix Tree)
 *
 * Trie (pronounced "try") is a tree data structure for efficient string operations.
 *
 * Time Complexity: O(m) for all operations where m = word/prefix length
 * Space Complexity: O(ALPHABET_SIZE * m * n) where n = number of keys
 */
public class ImplementTrie {

    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd = false;
    }

    private final TrieNode root = new TrieNode();

    public void insert(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            int idx = c - 'a';
            if (node.children[idx] == null) node.children[idx] = new TrieNode();
            node = node.children[idx];
        }
        node.isEnd = true;
    }

    public boolean search(String word) {
        TrieNode node = find(word);
        return node != null && node.isEnd;
    }

    public boolean startsWith(String prefix) {
        return find(prefix) != null;
    }

    // Count words with given prefix
    public int countWordsWithPrefix(String prefix) {
        TrieNode node = find(prefix);
        if (node == null) return 0;
        return countWords(node);
    }

    private int countWords(TrieNode node) {
        int count = node.isEnd ? 1 : 0;
        for (TrieNode child : node.children) if (child != null) count += countWords(child);
        return count;
    }

    public boolean delete(String word) {
        return deleteHelper(root, word, 0);
    }

    private boolean deleteHelper(TrieNode node, String word, int depth) {
        if (node == null) return false;
        if (depth == word.length()) {
            if (!node.isEnd) return false;
            node.isEnd = false;
            return isEmpty(node);
        }
        int idx = word.charAt(depth) - 'a';
        if (deleteHelper(node.children[idx], word, depth + 1)) {
            node.children[idx] = null;
            return !node.isEnd && isEmpty(node);
        }
        return false;
    }

    private boolean isEmpty(TrieNode node) {
        for (TrieNode child : node.children) if (child != null) return false;
        return true;
    }

    private TrieNode find(String prefix) {
        TrieNode node = root;
        for (char c : prefix.toCharArray()) {
            int idx = c - 'a';
            if (node.children[idx] == null) return null;
            node = node.children[idx];
        }
        return node;
    }
}

// Updated: 2023-07-15

// Updated: 2023-08-04

// Updated: 2023-08-22

// Updated: 2023-10-31

// Updated: 2023-11-02

// Updated: 2023-11-06

// Updated: 2023-11-28

// Updated: 2023-12-15

// Updated: 2023-12-24

// Updated: 2024-04-22

// Updated: 2024-05-13

// Updated: 2024-05-23

// Updated: 2024-08-22

// Updated: 2024-08-30

// Updated: 2024-09-26

// Updated: 2024-11-10

// Updated: 2025-01-31

// Updated: 2025-02-28

// Updated: 2025-04-21

// Updated: 2025-05-28

// Updated: 2025-06-08

// Updated: 2025-07-09

// Updated: 2025-07-18

// Updated: 2025-07-21

// Updated: 2025-08-15

// Updated: 2025-12-02

// Updated: 2025-12-29

// Updated: 2026-02-22
