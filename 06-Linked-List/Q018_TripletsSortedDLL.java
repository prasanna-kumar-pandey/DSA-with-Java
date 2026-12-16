/*
 * Problem   : Count triplets in a sorted DLL whose sum is equal to given value “X”.
 * Sheets    : Love Babbar 450 #147 (LinkedList)
 *
 * QUESTION
 * Count triplets in a sorted doubly linked list whose sum equals x.
 *
 * APPROACH
 * Fix the first node; use two pointers on the rest — one moving forward from the next node, one moving backward from the tail (possible because the list is doubly linked).
 *
 * COMPLEXITY: Time O(n²), Space O(1)
 *
 * Run: java Q018_TripletsSortedDLL.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q018_TripletsSortedDLL {
    static class Node { int val; Node prev, next; Node(int v) { val = v; } }

    static Node build(int... a) {
        Node d = new Node(0), t = d;
        for (int x : a) { Node n = new Node(x); t.next = n; n.prev = t; t = n; }
        if (d.next != null) d.next.prev = null;
        return d.next;
    }

    static int countTriplets(Node head, int x) {
        Node tail = head;
        while (tail.next != null) tail = tail.next;
        int count = 0;
        for (Node a = head; a != null; a = a.next) {
            Node l = a.next, r = tail;
            while (l != null && r != null && l != r && r.next != l) {
                int s = a.val + l.val + r.val;
                if (s == x) { count++; l = l.next; r = r.prev; }
                else if (s < x) l = l.next;
                else r = r.prev;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        check(countTriplets(build(1, 2, 4, 5, 6, 8, 9), 17), 2);
        check(countTriplets(build(1, 2, 4, 5, 6, 8, 9), 15), 5);
        check(countTriplets(build(1, 2, 3), 6), 1);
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
