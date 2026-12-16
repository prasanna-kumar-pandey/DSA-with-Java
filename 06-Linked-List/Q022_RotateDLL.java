/*
 * Problem   : Rotate DoublyLinked list by N nodes.
 * Sheets    : Love Babbar 450 #149 (LinkedList)
 *
 * QUESTION
 * Rotate a doubly linked list counter-clockwise (to the left) by N nodes.
 *
 * APPROACH
 * The (N+1)-th node becomes the head: detach the first N nodes and attach them after the tail, fixing the prev/next pointers at both joints.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q022_RotateDLL.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q022_RotateDLL {
    static class Node { int val; Node prev, next; Node(int v) { val = v; } }

    static Node build(int... a) {
        Node d = new Node(0), t = d;
        for (int x : a) { Node n = new Node(x); t.next = n; n.prev = t; t = n; }
        if (d.next != null) d.next.prev = null;
        return d.next;
    }

    static List<Integer> forward(Node h) { List<Integer> l = new ArrayList<>(); for (; h != null; h = h.next) l.add(h.val); return l; }

    static Node rotate(Node head, int n) {
        if (n == 0 || head == null) return head;
        Node cur = head;
        for (int i = 1; i < n && cur.next != null; i++) cur = cur.next;
        if (cur.next == null) return head;              // n >= length: unchanged
        Node newHead = cur.next, tail = newHead;
        while (tail.next != null) tail = tail.next;
        cur.next = null;
        newHead.prev = null;
        tail.next = head;
        head.prev = tail;
        return newHead;
    }

    public static void main(String[] args) {
        check(forward(rotate(build(1, 2, 3, 4, 5, 6), 2)), List.of(3, 4, 5, 6, 1, 2));
        check(forward(rotate(build(1, 2, 3, 4, 5, 6), 0)), List.of(1, 2, 3, 4, 5, 6));
        Node r = rotate(build(1, 2, 3, 4), 1);           // 2 3 4 1
        check(r.next.next.next.prev.val, 4);             // prev pointer of the moved node is fixed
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
