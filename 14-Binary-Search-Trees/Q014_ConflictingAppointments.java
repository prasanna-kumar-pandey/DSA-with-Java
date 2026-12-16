/*
 * Problem   : Given "n" appointments, find the conflicting appointments
 * Sheets    : Love Babbar 450 #214 (Binary Search Trees)
 *
 * QUESTION
 * Appointments [start, end) arrive in order. Print every appointment that conflicts with some earlier appointment.
 *
 * APPROACH
 * Interval tree: a BST keyed by start where each node also stores the maximum end in its subtree. Overlap search: if the left subtree's max end > new start, an overlap may be on the left — go left; else go right. Then insert the appointment.
 *
 * COMPLEXITY: Time O(n log n) for a balanced tree (O(n²) worst for this simple BST), Space O(n)
 *
 * Run: java Q014_ConflictingAppointments.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q014_ConflictingAppointments {
    static class Node {
        int lo, hi, max;
        Node left, right;
        Node(int l, int h) { lo = l; hi = h; max = h; }
    }

    static Node insert(Node root, int lo, int hi) {
        if (root == null) return new Node(lo, hi);
        if (lo < root.lo) root.left = insert(root.left, lo, hi); else root.right = insert(root.right, lo, hi);
        root.max = Math.max(root.max, hi);
        return root;
    }

    static Node overlap(Node root, int lo, int hi) {
        while (root != null) {
            if (root.lo < hi && lo < root.hi) return root;
            if (root.left != null && root.left.max > lo) root = root.left; else root = root.right;
        }
        return null;
    }

    static List<String> conflicts(int[][] appts) {
        List<String> out = new ArrayList<>();
        Node root = null;
        for (int[] a : appts) {
            Node o = overlap(root, a[0], a[1]);
            if (o != null) out.add("[" + a[0] + "," + a[1] + "] conflicts with [" + o.lo + "," + o.hi + "]");
            root = insert(root, a[0], a[1]);
        }
        return out;
    }

    public static void main(String[] args) {
        List<String> c = conflicts(new int[][]{{1, 5}, {3, 7}, {2, 6}, {10, 15}, {5, 6}, {4, 100}});
        check(c.size(), 4);
        check(c.get(0), "[3,7] conflicts with [1,5]");
        check(c.get(2).startsWith("[5,6]"), true);
        c.forEach(s -> System.out.println("  " + s));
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
