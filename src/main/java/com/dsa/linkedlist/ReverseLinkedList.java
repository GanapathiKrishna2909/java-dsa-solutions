package com.dsa.linkedlist;

/**
 * LeetCode #206 - Reverse Linked List
 * LeetCode #92  - Reverse Linked List II (partial reversal)
 */
public class ReverseLinkedList {

    public static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    // ─── Approach 1: Iterative ────────────────────────────────────────────────
    // Time: O(n), Space: O(1)
    public ListNode reverseListIterative(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    // ─── Approach 2: Recursive ───────────────────────────────────────────────
    // Time: O(n), Space: O(n) due to call stack
    public ListNode reverseListRecursive(ListNode head) {
        if (head == null || head.next == null) return head;
        ListNode newHead = reverseListRecursive(head.next);
        head.next.next = head;
        head.next = null;
        return newHead;
    }

    // ─── Approach 3: Reverse between positions (LeetCode #92) ────────────────
    // Time: O(n), Space: O(1)
    // Reverse nodes from position left to right (1-indexed)
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null || left == right) return head;

        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;

        // Move prev to node just before position 'left'
        for (int i = 1; i < left; i++) prev = prev.next;

        ListNode curr = prev.next;
        // Reverse (right - left) times
        for (int i = 0; i < right - left; i++) {
            ListNode next = curr.next;
            curr.next = next.next;
            next.next = prev.next;
            prev.next = next;
        }
        return dummy.next;
    }

    public ListNode reverseList(ListNode head) {
        return reverseListIterative(head);
    }
}

// Updated: 2023-07-11

// Updated: 2023-07-28

// Updated: 2024-02-16

// Updated: 2024-03-03

// Updated: 2024-03-15

// Updated: 2024-03-29

// Updated: 2024-05-13

// Updated: 2024-12-12

// Updated: 2025-01-10

// Updated: 2025-02-26

// Updated: 2025-03-18

// Updated: 2025-04-02

// Updated: 2025-04-17

// Updated: 2025-05-22

// Updated: 2025-06-13

// Updated: 2025-06-14

// Updated: 2025-07-17

// Updated: 2025-09-30

// Updated: 2025-09-30
