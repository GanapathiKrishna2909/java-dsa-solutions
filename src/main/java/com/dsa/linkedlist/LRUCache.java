package com.dsa.linkedlist;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode #146 - LRU Cache
 *
 * Design a data structure implementing LRU (Least Recently Used) eviction.
 *
 * Both get(key) and put(key, val) must run in O(1) average time.
 *
 * Solution: Doubly Linked List (for O(1) removal/insertion) + HashMap (for O(1) lookup)
 *
 * Time:  O(1) for both get and put
 * Space: O(capacity)
 */
public class LRUCache {

    private static class Node {
        int key, val;
        Node prev, next;
        Node(int key, int val) { this.key = key; this.val = val; }
    }

    private final int capacity;
    private final Map<Integer, Node> map;
    // Sentinel nodes to avoid null checks
    private final Node head; // Most Recently Used end
    private final Node tail; // Least Recently Used end

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>(capacity);
        head = new Node(-1, -1); // dummy head
        tail = new Node(-1, -1); // dummy tail
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        if (!map.containsKey(key)) return -1;
        Node node = map.get(key);
        moveToFront(node); // Mark as recently used
        return node.val;
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            Node node = map.get(key);
            node.val = value;
            moveToFront(node);
        } else {
            if (map.size() == capacity) {
                // Evict LRU (node just before tail)
                Node lru = tail.prev;
                remove(lru);
                map.remove(lru.key);
            }
            Node newNode = new Node(key, value);
            insertAtFront(newNode);
            map.put(key, newNode);
        }
    }

    private void moveToFront(Node node) {
        remove(node);
        insertAtFront(node);
    }

    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void insertAtFront(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }
}

// Updated: 2023-07-01

// Updated: 2023-08-21

// Updated: 2023-08-22

// Updated: 2023-09-06

// Updated: 2023-10-02

// Updated: 2023-11-02

// Updated: 2024-01-04

// Updated: 2024-02-20

// Updated: 2024-03-15

// Updated: 2024-04-22

// Updated: 2024-05-21

// Updated: 2024-05-22

// Updated: 2024-08-05

// Updated: 2024-09-10

// Updated: 2024-10-22

// Updated: 2024-11-09

// Updated: 2024-12-09

// Updated: 2025-01-09

// Updated: 2025-01-16

// Updated: 2025-02-04

// Updated: 2025-04-06

// Updated: 2025-04-15

// Updated: 2025-04-23

// Updated: 2025-04-25

// Updated: 2025-04-28

// Updated: 2025-05-25

// Updated: 2025-06-16

// Updated: 2025-06-18

// Updated: 2025-06-19

// Updated: 2025-09-03

// Updated: 2025-09-25

// Updated: 2025-10-03

// Updated: 2025-10-08

// Updated: 2025-10-09

// Updated: 2025-10-28

// Updated: 2025-12-24

// Updated: 2026-01-16

// Updated: 2026-03-06
