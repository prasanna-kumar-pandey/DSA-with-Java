/*
 * Problem   : Insert a node in DLL
 * Sheets    : Striver A2Z #129 (Step 6.2: Learn Doubly LinkedList)
 * Practice  : https://takeuforward.org/data-structure/insert-at-end-of-doubly-linked-list/
 *
 * QUESTION
 * Insert into a doubly linked list: before the head, after the tail, and before the k-th node.
 *
 * APPROACH
 * Every insertion fixes up to four links: node.prev, node.next, and the neighbours' next/prev.
 *
 * COMPLEXITY: Head O(1), tail/k-th O(n); Space O(1)
 *
 * Run: java Q013_InsertNodeDLL.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q013_InsertNodeDLL {
    static class Node { int val; Node prev, next; Node(int v) { val = v; } }

    static Node insertHead(Node head, int v) {
        Node n = new Node(v);
        n.next = head;
        if (head != null) head.prev = n;
        return n;
    }

    static Node insertTail(Node head, int v) {
        Node n = new Node(v);
        if (head == null) return n;
        Node t = head;
        while (t.next != null) t = t.next;
        t.next = n;
        n.prev = t;
        return head;
    }

    static Node insertBeforeK(Node head, int k, int v) {              // 1-based
        if (k == 1) return insertHead(head, v);
        Node cur = head;
        for (int i = 1; i < k && cur != null; i++) cur = cur.next;
        if (cur == null) return insertTail(head, v);
        Node n = new Node(v);
        n.prev = cur.prev;
        n.next = cur;
        cur.prev.next = n;
        cur.prev = n;
        return head;
    }

    static Node build(int... a) { Node h = null; for (int x : a) h = insertTail(h, x); return h; }
    static List<Integer> toList(Node h) { List<Integer> l = new ArrayList<>(); Node last = null; for (; h != null; last = h, h = h.next) l.add(h.val); for (; last != null && last.prev != null; last = last.prev) if (last.prev.next != last) throw new AssertionError("broken prev link"); return l; }

    public static void main(String[] args) {
        check(toList(insertHead(build(2, 3), 1)), List.of(1, 2, 3));
        check(toList(insertTail(build(2, 3), 4)), List.of(2, 3, 4));
        check(toList(insertBeforeK(build(10, 20, 30), 3, 25)), List.of(10, 20, 25, 30));
        check(toList(insertBeforeK(build(10, 20, 30), 1, 5)), List.of(5, 10, 20, 30));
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
