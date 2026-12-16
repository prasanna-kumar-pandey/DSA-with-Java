/*
 * Problem   : Flattening of LL
 * Sheets    : Striver A2Z #152 (Step 6.5: Hard Problems of LL) · Love Babbar 450 #153 (LinkedList)
 * Practice  : https://takeuforward.org/data-structure/flattening-a-linked-list/
 *
 * QUESTION
 * Each node has a next pointer (to the next head) and a bottom pointer to a sorted list. All lists are sorted. Flatten everything into one sorted list using bottom pointers.
 *
 * APPROACH
 * Recursively flatten the list starting at head.next, then merge it with the current bottom list (merge of two sorted lists along bottom pointers).
 *
 * COMPLEXITY: Time O(N·k) where N = total nodes and k = number of heads, Space O(k) recursion
 *
 * Run: java Q046_FlattenLinkedList.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q046_FlattenLinkedList {
    static class Node { int val; Node next, bottom; Node(int v) { val = v; } }

    static Node merge(Node a, Node b) {
        Node d = new Node(0), t = d;
        while (a != null && b != null) {
            if (a.val <= b.val) { t.bottom = a; a = a.bottom; } else { t.bottom = b; b = b.bottom; }
            t = t.bottom;
            t.next = null;
        }
        t.bottom = a != null ? a : b;
        return d.bottom;
    }

    static Node flatten(Node head) {
        if (head == null || head.next == null) return head;
        Node rest = flatten(head.next);
        head.next = null;
        return merge(head, rest);
    }

    static Node column(int... a) { Node d = new Node(0), t = d; for (int x : a) { t.bottom = new Node(x); t = t.bottom; } return d.bottom; }
    static List<Integer> toList(Node h) { List<Integer> l = new ArrayList<>(); for (; h != null; h = h.bottom) l.add(h.val); return l; }

    public static void main(String[] args) {
        Node h = column(5, 7, 8, 30);
        h.next = column(10, 20);
        h.next.next = column(19, 22, 50);
        h.next.next.next = column(28, 35, 40, 45);
        check(toList(flatten(h)), List.of(5, 7, 8, 10, 19, 20, 22, 28, 30, 35, 40, 45, 50));
        check(toList(flatten(column(1, 2))), List.of(1, 2));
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
