/*
 * Problem   : Remove duplicates from sorted DLL
 * Sheets    : Striver A2Z #149 (Step 6.4: Medium Problems of DLL)
 *
 * QUESTION
 * Remove duplicate values from a sorted doubly linked list.
 *
 * APPROACH
 * For each node skip all following nodes with the same value and link the node to the next distinct one (fixing its prev).
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q043_RemoveDuplicatesSortedDLL.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q043_RemoveDuplicatesSortedDLL {
    static class Node { int val; Node prev, next; Node(int v) { val = v; } }

    static Node removeDuplicates(Node head) {
        Node cur = head;
        while (cur != null) {
            Node nxt = cur.next;
            while (nxt != null && nxt.val == cur.val) nxt = nxt.next;
            cur.next = nxt;
            if (nxt != null) nxt.prev = cur;
            cur = nxt;
        }
        return head;
    }

    static Node build(int... a) { Node h = null, t = null; for (int x : a) { Node n = new Node(x); if (h == null) h = n; else { t.next = n; n.prev = t; } t = n; } return h; }
    static List<Integer> toList(Node h) { List<Integer> l = new ArrayList<>(); for (; h != null; h = h.next) { if (h.next != null && h.next.prev != h) throw new AssertionError(); l.add(h.val); } return l; }

    public static void main(String[] args) {
        check(toList(removeDuplicates(build(1, 1, 1, 2, 3, 4))), List.of(1, 2, 3, 4));
        check(toList(removeDuplicates(build(1, 2, 2, 3, 3, 4, 4))), List.of(1, 2, 3, 4));
        check(toList(removeDuplicates(build(5))), List.of(5));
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
