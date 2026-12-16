/*
 * Problem   : Rotate a Doubly Linked list in group of Given Size.[Very IMP]
 * Sheets    : Love Babbar 450 #150 (LinkedList)
 *
 * QUESTION
 * Reverse a doubly linked list in groups of size k (the last group may be smaller and is reversed too).
 *
 * APPROACH
 * Recursively: reverse the first k nodes by swapping prev/next of each node, then attach the result of the rest of the list to the old first node (now the group's tail).
 *
 * COMPLEXITY: Time O(n), Space O(n / k) recursion
 *
 * Run: java Q024_ReverseDLLInGroups.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q024_ReverseDLLInGroups {
    static class Node { int val; Node prev, next; Node(int v) { val = v; } }

    static Node build(int... a) {
        Node d = new Node(0), t = d;
        for (int x : a) { Node n = new Node(x); t.next = n; n.prev = t; t = n; }
        if (d.next != null) d.next.prev = null;
        return d.next;
    }

    static List<Integer> forward(Node h) { List<Integer> l = new ArrayList<>(); for (; h != null; h = h.next) l.add(h.val); return l; }

    static Node reverseGroups(Node head, int k) {
        if (head == null) return null;
        Node cur = head, newHead = null;
        int count = 0;
        while (cur != null && count < k) {
            Node next = cur.next;
            cur.next = cur.prev;
            cur.prev = next;
            newHead = cur;
            cur = next;
            count++;
        }
        newHead.prev = null;
        head.next = reverseGroups(cur, k);
        if (head.next != null) head.next.prev = head;
        return newHead;
    }

    public static void main(String[] args) {
        check(forward(reverseGroups(build(10, 8, 4, 2), 2)), List.of(8, 10, 2, 4));
        check(forward(reverseGroups(build(1, 2, 3, 4, 5, 6, 7), 3)), List.of(3, 2, 1, 6, 5, 4, 7));
        Node h = reverseGroups(build(1, 2, 3, 4), 3);
        check(h.next.next.next.prev.val, 1);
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
