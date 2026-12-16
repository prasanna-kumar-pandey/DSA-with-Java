/*
 * Problem   : Find pairs with given sum in DLL
 * Sheets    : Striver A2Z #148 (Step 6.4: Medium Problems of DLL) · Love Babbar 450 #146 (LinkedList)
 *
 * QUESTION
 * A sorted doubly linked list of distinct values: find all pairs whose sum equals target.
 *
 * APPROACH
 * Two pointers: left from the head, right from the tail. Sum too small → move left forward; too big → move right back; equal → record and move both. Stop when they meet or cross.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q042_PairsWithSumDLL.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q042_PairsWithSumDLL {
    static class Node { int val; Node prev, next; Node(int v) { val = v; } }

    static List<List<Integer>> pairs(Node head, int target) {
        List<List<Integer>> res = new ArrayList<>();
        if (head == null) return res;
        Node l = head, r = head;
        while (r.next != null) r = r.next;
        while (l != r && r.next != l) {
            int s = l.val + r.val;
            if (s == target) { res.add(List.of(l.val, r.val)); l = l.next; r = r.prev; }
            else if (s < target) l = l.next;
            else r = r.prev;
        }
        return res;
    }

    static Node build(int... a) { Node h = null, t = null; for (int x : a) { Node n = new Node(x); if (h == null) h = n; else { t.next = n; n.prev = t; } t = n; } return h; }

    public static void main(String[] args) {
        check(pairs(build(1, 2, 4, 5, 6, 8, 9), 7), List.of(List.of(1, 6), List.of(2, 5)));
        check(pairs(build(1, 5, 6), 6), List.of(List.of(1, 5)));
        check(pairs(build(1, 2), 10), List.of());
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
