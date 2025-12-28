package com.dsa.linkedlist;

import com.dsa.linkedlist.ReverseLinkedList.ListNode;
import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode #141 - Linked List Cycle
 * LeetCode #142 - Linked List Cycle II (find cycle start)
 */
public class DetectCycle {

    // ─── Approach 1: Floyd's Cycle Detection (Tortoise and Hare) ─────────────
    // Time: O(n), Space: O(1)
    // Slow pointer moves 1 step, fast pointer moves 2 steps.
    // If there's a cycle, they must eventually meet.
    public boolean hasCycle(ListNode head) {
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    // ─── Find cycle start (LeetCode #142) ─────────────────────────────────────
    // Time: O(n), Space: O(1)
    // Mathematical proof: when slow and fast meet inside cycle at distance k from start,
    // moving another pointer from head at same speed will meet slow at cycle entry.
    public ListNode detectCycleStart(ListNode head) {
        ListNode slow = head, fast = head;
        boolean hasCycle = false;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) { hasCycle = true; break; }
        }
        if (!hasCycle) return null;

        ListNode finder = head;
        while (finder != slow) {
            finder = finder.next;
            slow = slow.next;
        }
        return finder;
    }

    // ─── Approach 2: HashSet ──────────────────────────────────────────────────
    // Time: O(n), Space: O(n)
    public boolean hasCycleHashSet(ListNode head) {
        Set<ListNode> visited = new HashSet<>();
        while (head != null) {
            if (!visited.add(head)) return true;
            head = head.next;
        }
        return false;
    }
}

// Updated: 2023-07-18

// Updated: 2023-09-22

// Updated: 2023-11-17

// Updated: 2023-11-22

// Updated: 2023-12-21

// Updated: 2024-01-06

// Updated: 2024-03-07

// Updated: 2024-06-11

// Updated: 2024-07-09

// Updated: 2024-08-04

// Updated: 2024-10-12

// Updated: 2024-10-14

// Updated: 2024-11-29

// Updated: 2024-12-17

// Updated: 2024-12-27

// Updated: 2024-12-31

// Updated: 2025-01-29

// Updated: 2025-06-02

// Updated: 2025-06-08

// Updated: 2025-07-21

// Updated: 2025-07-31

// Updated: 2025-08-30

// Updated: 2025-10-29

// Updated: 2025-12-07

// Updated: 2025-12-28
