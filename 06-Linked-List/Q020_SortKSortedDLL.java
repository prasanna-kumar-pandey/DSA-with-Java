/*
 * Problem   : Sort a “k”sorted Doubly Linked list.[Very IMP]
 * Sheets    : Love Babbar 450 #148 (LinkedList)
 *
 * QUESTION
 * Each node of a doubly linked list is at most k positions away from its sorted position. Sort the list.
 *
 * APPROACH
 * Keep a min-heap of the next k + 1 nodes: the smallest of them must be the next node of the sorted list. Pop, append (fixing prev/next), push the following node.
 *
 * COMPLEXITY: Time O(n log k), Space O(k)
 *
 * Run: java Q020_SortKSortedDLL.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q020_SortKSortedDLL {
    static class Node { int val; Node prev, next; Node(int v) { val = v; } }

    static Node build(int... a) {
        Node d = new Node(0), t = d;
        for (int x : a) { Node n = new Node(x); t.next = n; n.prev = t; t = n; }
        if (d.next != null) d.next.prev = null;
        return d.next;
    }

    static List<Integer> forward(Node h) { List<Integer> l = new ArrayList<>(); for (; h != null; h = h.next) l.add(h.val); return l; }

    static Node sortK(Node head, int k) {
        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(n -> n.val));
        Node cur = head;
        for (int i = 0; i <= k && cur != null; i++, cur = cur.next) pq.offer(cur);
        Node dummy = new Node(0), tail = dummy;
        while (!pq.isEmpty()) {
            Node n = pq.poll();
            tail.next = n;
            n.prev = tail == dummy ? null : tail;
            tail = n;
            if (cur != null) { pq.offer(cur); cur = cur.next; }
        }
        tail.next = null;
        return dummy.next;
    }

    public static void main(String[] args) {
        Node s = sortK(build(3, 6, 2, 12, 56, 8), 2);
        check(forward(s), List.of(2, 3, 6, 8, 12, 56));
        Node t = s;
        while (t.next != null) t = t.next;
        List<Integer> back = new ArrayList<>();
        for (; t != null; t = t.prev) back.add(t.val);
        check(back, List.of(56, 12, 8, 6, 3, 2));                 // prev links are correct too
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
