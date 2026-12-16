/*
 * Problem   : Remove Duplicates in a sorted Linked List.
 * Sheets    : Love Babbar 450 #131 (LinkedList)
 *
 * QUESTION
 * Remove duplicate values from a sorted singly linked list.
 *
 * APPROACH
 * Walk the list; while the next node has the same value as the current one, unlink it.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q002_RemoveDuplicatesSortedLL.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q002_RemoveDuplicatesSortedLL {
    static class Node { int val; Node next; Node(int v) { val = v; } }
    static Node build(int... a) { Node d = new Node(0), t = d; for (int x : a) { t.next = new Node(x); t = t.next; } return d.next; }
    static List<Integer> toList(Node h) { List<Integer> l = new ArrayList<>(); for (; h != null; h = h.next) l.add(h.val); return l; }

    static Node removeDuplicates(Node head) {
        for (Node cur = head; cur != null; ) {
            if (cur.next != null && cur.next.val == cur.val) cur.next = cur.next.next;
            else cur = cur.next;
        }
        return head;
    }

    public static void main(String[] args) {
        check(toList(removeDuplicates(build(2, 2, 4, 5))), List.of(2, 4, 5));
        check(toList(removeDuplicates(build(2, 2, 2, 2, 2))), List.of(2));
        check(toList(removeDuplicates(build())), List.of());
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
