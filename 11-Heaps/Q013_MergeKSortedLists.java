/*
 * Problem   : Merge M sorted Lists
 * Sheets    : Striver A2Z #248 (Step 11.2: Medium Problems) · Love Babbar 450 #156 (LinkedList) · Love Babbar 450 #320 (Heap)
 * Practice  : https://leetcode.com/problems/merge-k-sorted-lists/
 *
 * QUESTION
 * Merge k sorted linked lists into one sorted list.
 *
 * APPROACH
 * Put the head of every list into a min-heap ordered by value. Repeatedly take the smallest node, append it, and push its successor.
 *
 * COMPLEXITY: Time O(N log k) for N nodes in total, Space O(k)
 *
 * Run: java Q013_MergeKSortedLists.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q013_MergeKSortedLists {
    static class Node { int val; Node next; Node(int v) { val = v; } }

    static Node mergeKLists(Node[] lists) {
        PriorityQueue<Node> pq = new PriorityQueue<>((x, y) -> Integer.compare(x.val, y.val));
        for (Node h : lists) if (h != null) pq.offer(h);
        Node dummy = new Node(0), t = dummy;
        while (!pq.isEmpty()) {
            Node n = pq.poll();
            t.next = n;
            t = n;
            if (n.next != null) pq.offer(n.next);
        }
        return dummy.next;
    }

    static Node build(int... a) { Node d = new Node(0), t = d; for (int x : a) { t.next = new Node(x); t = t.next; } return d.next; }
    static List<Integer> toList(Node h) { List<Integer> l = new ArrayList<>(); for (; h != null; h = h.next) l.add(h.val); return l; }

    public static void main(String[] args) {
        check(toList(mergeKLists(new Node[]{build(1, 4, 5), build(1, 3, 4), build(2, 6)})), List.of(1, 1, 2, 3, 4, 4, 5, 6));
        check(toList(mergeKLists(new Node[]{})), List.of());
        check(toList(mergeKLists(new Node[]{null, build(1)})), List.of(1));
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
