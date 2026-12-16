/*
 * Problem   : Delete nodes which have a greater value on right side
 * Sheets    : Love Babbar 450 #158 (LinkedList)
 *
 * QUESTION
 * Delete every node that has a node with a greater value anywhere to its right.
 *
 * APPROACH
 * Reverse the list; walk keeping the maximum so far and delete nodes smaller than it; reverse back. (Equivalently recursion from the right.)
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q032_DeleteNodesGreaterOnRight.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q032_DeleteNodesGreaterOnRight {
    static class Node { int val; Node next; Node(int v) { val = v; } }
    static Node build(int... a) { Node d = new Node(0), t = d; for (int x : a) { t.next = new Node(x); t = t.next; } return d.next; }
    static List<Integer> toList(Node h) { List<Integer> l = new ArrayList<>(); for (; h != null; h = h.next) l.add(h.val); return l; }

    static Node reverse(Node h) { Node prev = null; while (h != null) { Node n = h.next; h.next = prev; prev = h; h = n; } return prev; }

    static Node compute(Node head) {
        Node r = reverse(head), cur = r;
        int max = r.val;
        while (cur.next != null) {
            if (cur.next.val < max) cur.next = cur.next.next;
            else { cur = cur.next; max = cur.val; }
        }
        return reverse(r);
    }

    public static void main(String[] args) {
        check(toList(compute(build(12, 15, 10, 11, 5, 6, 2, 3))), List.of(15, 11, 6, 3));
        check(toList(compute(build(10, 20, 30, 40, 50, 60))), List.of(60));
        check(toList(compute(build(5, 4, 3))), List.of(5, 4, 3));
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
