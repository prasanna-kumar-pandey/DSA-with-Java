/*
 * Problem   : Deleting a node in LinkedList
 * Sheets    : Striver A2Z #125 (Step 6.1: Learn 1D LinkedList)
 * Practice  : https://leetcode.com/problems/delete-node-in-a-linked-list/
 *
 * QUESTION
 * Delete from a singly linked list: the head, the tail, the k-th node, the first node with a value — and LeetCode 237: delete a given node when you only have access to that node (not the head).
 *
 * APPROACH
 * Head: return head.next. Others: walk to the node before the one to delete and bypass it (prev.next = prev.next.next). With only the node: copy the next node's value into it and bypass the next node.
 *
 * COMPLEXITY: O(n) to find the position, O(1) to unlink; Space O(1)
 *
 * Run: java Q005_DeleteNodeLL.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q005_DeleteNodeLL {
    static class Node { int val; Node next; Node(int v) { val = v; } }

    static Node deleteHead(Node head) { return head == null ? null : head.next; }

    static Node deleteTail(Node head) {
        if (head == null || head.next == null) return null;
        Node cur = head;
        while (cur.next.next != null) cur = cur.next;
        cur.next = null;
        return head;
    }

    static Node deleteK(Node head, int k) {
        if (head == null) return null;
        if (k == 1) return head.next;
        Node cur = head;
        for (int i = 1; cur.next != null && i < k - 1; i++) cur = cur.next;
        if (cur.next != null) cur.next = cur.next.next;
        return head;
    }

    static Node deleteValue(Node head, int v) {
        Node dummy = new Node(0);
        dummy.next = head;
        for (Node cur = dummy; cur.next != null; cur = cur.next)
            if (cur.next.val == v) { cur.next = cur.next.next; break; }
        return dummy.next;
    }

    static void deleteGivenNode(Node node) {                     // node is not the tail
        node.val = node.next.val;
        node.next = node.next.next;
    }

    static Node build(int... a) { Node d = new Node(0), t = d; for (int x : a) { t.next = new Node(x); t = t.next; } return d.next; }
    static List<Integer> toList(Node h) { List<Integer> l = new ArrayList<>(); for (; h != null; h = h.next) l.add(h.val); return l; }

    public static void main(String[] args) {
        check(toList(deleteHead(build(1, 2, 3))), List.of(2, 3));
        check(toList(deleteTail(build(1, 2, 3))), List.of(1, 2));
        check(toList(deleteK(build(1, 2, 3, 4), 3)), List.of(1, 2, 4));
        check(toList(deleteValue(build(4, 5, 1, 9), 1)), List.of(4, 5, 9));
        Node h = build(4, 5, 1, 9);
        deleteGivenNode(h.next);                                     // delete 5 without the head
        check(toList(h), List.of(4, 1, 9));
    }

    // ===== test helper: prints each result and stops with an error if an answer is wrong =====
    static void check(Object got, Object expected) {
        String g = show(got), e = show(expected);
        if (!g.equals(e)) throw new AssertionError("expected " + e + " but got " + g);
        System.out.println("  -> " + g + "   [OK]");
    }
    static void checkNear(double got, double expected) {
        if (Math.abs(got - expected) > 1e-6 * Math.max(1, Math.abs(expected))) throw new AssertionError("expected " + expected + " but got " + got);
        System.out.println("  -> " + got + "   [OK]");
    }
    static String show(Object o) {
        if (o == null) return "null";
        if (o instanceof int[] a) return Arrays.toString(a);
        if (o instanceof long[] a) return Arrays.toString(a);
        if (o instanceof double[] a) return Arrays.toString(a);
        if (o instanceof char[] a) return Arrays.toString(a);
        if (o instanceof boolean[] a) return Arrays.toString(a);
        if (o instanceof Object[] a) return Arrays.deepToString(a);
        return String.valueOf(o);
    }
}
