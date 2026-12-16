/*
 * Problem   : Reverse a LinkedList [Iterative]
 * Sheets    : Striver A2Z #133 (Step 6.3: Medium Problems of LL) · Striver A2Z #134 (Step 6.3: Medium Problems of LL) · Love Babbar 450 #126 (LinkedList)
 * Practice  : https://leetcode.com/problems/reverse-linked-list/
 *
 * QUESTION
 * Reverse a singly linked list, iteratively and recursively.
 *
 * APPROACH
 * Iterative: walk with prev and cur; save cur.next, point cur.next to prev, advance both. Recursive: reverse the rest (head.next onwards), then make head.next point back to head and cut head.next.
 *
 * COMPLEXITY: Time O(n); Space O(1) iterative, O(n) recursive
 *
 * Run: java Q021_ReverseLinkedList.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q021_ReverseLinkedList {
    static class Node { int val; Node next; Node(int v) { val = v; } }

    static Node reverseIterative(Node head) {
        Node prev = null, cur = head;
        while (cur != null) {
            Node next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        return prev;
    }

    static Node reverseRecursive(Node head) {
        if (head == null || head.next == null) return head;
        Node newHead = reverseRecursive(head.next);
        head.next.next = head;
        head.next = null;
        return newHead;
    }

    static Node build(int... a) { Node d = new Node(0), t = d; for (int x : a) { t.next = new Node(x); t = t.next; } return d.next; }
    static List<Integer> toList(Node h) { List<Integer> l = new ArrayList<>(); for (; h != null; h = h.next) l.add(h.val); return l; }

    public static void main(String[] args) {
        check(toList(reverseIterative(build(1, 2, 3, 4, 5))), List.of(5, 4, 3, 2, 1));
        check(toList(reverseRecursive(build(1, 2, 3, 4, 5))), List.of(5, 4, 3, 2, 1));
        check(toList(reverseIterative(build(1, 2))), List.of(2, 1));
        check(toList(reverseRecursive(null)), List.of());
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
