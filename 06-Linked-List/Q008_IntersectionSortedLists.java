/*
 * Problem   : Intersection of two Sorted Linked List.
 * Sheets    : Love Babbar 450 #136 (LinkedList)
 *
 * QUESTION
 * Return a new list with the elements common to two sorted linked lists (each common value once per matching pair).
 *
 * APPROACH
 * Two pointers like merging: advance the smaller value; on equal values append to the result and advance both.
 *
 * COMPLEXITY: Time O(n + m), Space O(common)
 *
 * Run: java Q008_IntersectionSortedLists.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q008_IntersectionSortedLists {
    static class Node { int val; Node next; Node(int v) { val = v; } }
    static Node build(int... a) { Node d = new Node(0), t = d; for (int x : a) { t.next = new Node(x); t = t.next; } return d.next; }
    static List<Integer> toList(Node h) { List<Integer> l = new ArrayList<>(); for (; h != null; h = h.next) l.add(h.val); return l; }

    static Node intersection(Node a, Node b) {
        Node dummy = new Node(0), tail = dummy;
        while (a != null && b != null) {
            if (a.val < b.val) a = a.next;
            else if (a.val > b.val) b = b.next;
            else { tail.next = new Node(a.val); tail = tail.next; a = a.next; b = b.next; }
        }
        return dummy.next;
    }

    public static void main(String[] args) {
        check(toList(intersection(build(1, 2, 3, 4, 6), build(2, 4, 6, 8))), List.of(2, 4, 6));
        check(toList(intersection(build(10, 20, 40, 50), build(15, 40))), List.of(40));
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
