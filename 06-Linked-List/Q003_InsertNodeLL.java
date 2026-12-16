/*
 * Problem   : Inserting a node in LinkedList
 * Sheets    : Striver A2Z #124 (Step 6.1: Learn 1D LinkedList)
 * Practice  : https://takeuforward.org/data-structure/insert-node-at-beginning-of-linked-list/
 *
 * QUESTION
 * Insert a value into a singly linked list: at the head, at the tail, at position k (1-based), and before a given value.
 *
 * APPROACH
 * Head: the new node points to the old head. Tail: walk to the last node. Position k: walk to node k - 1 and splice the new node after it. Before a value: walk until cur.next holds the value.
 *
 * COMPLEXITY: Head O(1); others O(n); Space O(1)
 *
 * Run: java Q003_InsertNodeLL.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q003_InsertNodeLL {
    static class Node { int val; Node next; Node(int v) { val = v; } Node(int v, Node n) { val = v; next = n; } }

    static Node insertHead(Node head, int v) { return new Node(v, head); }

    static Node insertTail(Node head, int v) {
        if (head == null) return new Node(v);
        Node cur = head;
        while (cur.next != null) cur = cur.next;
        cur.next = new Node(v);
        return head;
    }

    static Node insertAt(Node head, int k, int v) {               // 1-based position
        if (k == 1) return new Node(v, head);
        Node cur = head;
        for (int i = 1; cur != null && i < k - 1; i++) cur = cur.next;
        if (cur != null) cur.next = new Node(v, cur.next);
        return head;
    }

    static Node insertBeforeValue(Node head, int target, int v) {
        if (head == null) return null;
        if (head.val == target) return new Node(v, head);
        for (Node cur = head; cur.next != null; cur = cur.next)
            if (cur.next.val == target) { cur.next = new Node(v, cur.next); break; }
        return head;
    }

    static Node build(int... a) { Node d = new Node(0), t = d; for (int x : a) { t.next = new Node(x); t = t.next; } return d.next; }
    static List<Integer> toList(Node h) { List<Integer> l = new ArrayList<>(); for (; h != null; h = h.next) l.add(h.val); return l; }

    public static void main(String[] args) {
        check(toList(insertHead(build(1, 2, 3), 0)), List.of(0, 1, 2, 3));
        check(toList(insertTail(build(1, 2, 3), 4)), List.of(1, 2, 3, 4));
        check(toList(insertTail(null, 7)), List.of(7));
        check(toList(insertAt(build(1, 2, 3), 3, 9)), List.of(1, 2, 9, 3));
        check(toList(insertAt(build(1, 2, 3), 1, 9)), List.of(9, 1, 2, 3));
        check(toList(insertBeforeValue(build(1, 2, 3), 3, 5)), List.of(1, 2, 5, 3));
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
