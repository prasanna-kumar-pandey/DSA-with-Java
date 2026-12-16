/*
 * Problem   : Find the length of the linkedlist [learn traversal]
 * Sheets    : Striver A2Z #126 (Step 6.1: Learn 1D LinkedList)
 *
 * QUESTION
 * Count the nodes of a linked list (iteratively and recursively).
 *
 * APPROACH
 * Traverse from the head following next until null, counting nodes.
 *
 * COMPLEXITY: Time O(n), Space O(1) iterative / O(n) recursive
 *
 * Run: java Q007_LengthOfLinkedList.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q007_LengthOfLinkedList {
    static class Node { int val; Node next; Node(int v) { val = v; } }

    static int length(Node head) { int c = 0; for (Node cur = head; cur != null; cur = cur.next) c++; return c; }
    static int lengthRec(Node head) { return head == null ? 0 : 1 + lengthRec(head.next); }

    static Node build(int... a) { Node d = new Node(0), t = d; for (int x : a) { t.next = new Node(x); t = t.next; } return d.next; }

    public static void main(String[] args) {
        check(length(build(1, 2, 3, 4, 5)), 5);
        check(lengthRec(build(2, 4)), 2);
        check(length(null), 0);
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
