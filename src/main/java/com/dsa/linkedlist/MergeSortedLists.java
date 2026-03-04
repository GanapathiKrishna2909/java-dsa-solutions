package com.dsa.linkedlist;

import com.dsa.linkedlist.ReverseLinkedList.ListNode;
import java.util.PriorityQueue;

/**
 * LeetCode #21  - Merge Two Sorted Lists
 * LeetCode #23  - Merge K Sorted Lists
 */
public class MergeSortedLists {

    // Merge two sorted lists — Iterative
    // Time: O(m+n), Space: O(1)
    public ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) { curr.next = l1; l1 = l1.next; }
            else { curr.next = l2; l2 = l2.next; }
            curr = curr.next;
        }
        curr.next = (l1 != null) ? l1 : l2;
        return dummy.next;
    }

    // Merge two sorted lists — Recursive
    // Time: O(m+n), Space: O(m+n) call stack
    public ListNode mergeTwoListsRecursive(ListNode l1, ListNode l2) {
        if (l1 == null) return l2;
        if (l2 == null) return l1;
        if (l1.val <= l2.val) { l1.next = mergeTwoListsRecursive(l1.next, l2); return l1; }
        else { l2.next = mergeTwoListsRecursive(l1, l2.next); return l2; }
    }

    // Merge K sorted lists using Min-Heap
    // Time: O(N log k) where N = total nodes, k = num lists
    // Space: O(k) for the heap
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> heap = new PriorityQueue<>((a, b) -> a.val - b.val);
        for (ListNode node : lists) {
            if (node != null) heap.offer(node);
        }
        ListNode dummy = new ListNode(0), curr = dummy;
        while (!heap.isEmpty()) {
            ListNode node = heap.poll();
            curr.next = node;
            curr = curr.next;
            if (node.next != null) heap.offer(node.next);
        }
        return dummy.next;
    }
}

// Updated: 2023-08-10

// Updated: 2023-09-01

// Updated: 2023-10-28

// Updated: 2023-10-31

// Updated: 2023-11-22

// Updated: 2023-12-17

// Updated: 2024-01-30

// Updated: 2024-02-10

// Updated: 2024-04-03

// Updated: 2024-04-23

// Updated: 2024-06-21

// Updated: 2024-07-10

// Updated: 2024-07-15

// Updated: 2024-08-10

// Updated: 2024-08-16

// Updated: 2024-12-05

// Updated: 2025-01-18

// Updated: 2025-03-15

// Updated: 2025-03-31

// Updated: 2025-05-23

// Updated: 2025-05-29

// Updated: 2025-06-20

// Updated: 2025-07-26

// Updated: 2025-10-10

// Updated: 2025-10-13

// Updated: 2025-10-17

// Updated: 2026-03-04
