/*
 * Problem   : Search an element in the LL
 * Sheets    : Striver A2Z #127 (Step 6.1: Learn 1D LinkedList)
 *
 * QUESTION
 * Check whether a value exists in a linked list (return its 1-based position or -1).
 *
 * APPROACH
 * Linear traversal comparing each node's value.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q009_SearchInLinkedList.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q009_SearchInLinkedList {
    static class Node { int val; Node next; Node(int v) { val = v; } }

    static int search(Node head, int key) {
        int pos = 1;
        for (Node cur = head; cur != null; cur = cur.next, pos++) if (cur.val == key) return pos;
        return -1;
    }

    static Node build(int... a) { Node d = new Node(0), t = d; for (int x : a) { t.next = new Node(x); t = t.next; } return d.next; }

    public static void main(String[] args) {
        check(search(build(1, 2, 3, 4), 3), 3);
        check(search(build(1, 2, 3, 4), 6), -1);
        check(search(null, 1), -1);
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
