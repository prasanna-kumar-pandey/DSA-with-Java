/*
 * Problem   : Deletion from a Circular Linked List.
 * Sheets    : Love Babbar 450 #144 (LinkedList)
 *
 * QUESTION
 * Delete the first node with a given key from a circular linked list (it may be the head or the only node).
 *
 * APPROACH
 * Find the node and its previous node by walking the circle. If deleting the head, the last node must point to the new head; if it is the only node the list becomes empty.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q016_DeleteCircularLL.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q016_DeleteCircularLL {
    static class Node { int val; Node next; Node(int v) { val = v; } }

    static Node circular(int... a) {
        Node head = new Node(a[0]), t = head;
        for (int i = 1; i < a.length; i++) { t.next = new Node(a[i]); t = t.next; }
        t.next = head;
        return head;
    }

    static List<Integer> toList(Node head) {
        List<Integer> l = new ArrayList<>();
        if (head == null) return l;
        Node cur = head;
        do { l.add(cur.val); cur = cur.next; } while (cur != head);
        return l;
    }

    static Node delete(Node head, int key) {
        if (head == null) return null;
        Node prev = head;
        while (prev.next != head) prev = prev.next;          // last node
        Node cur = head;
        do {
            if (cur.val == key) {
                if (cur == prev) return null;                // only node
                prev.next = cur.next;
                return cur == head ? cur.next : head;
            }
            prev = cur;
            cur = cur.next;
        } while (cur != head);
        return head;
    }

    public static void main(String[] args) {
        check(toList(delete(circular(2, 5, 7, 8, 10), 8)), List.of(2, 5, 7, 10));
        check(toList(delete(circular(2, 5, 7), 2)), List.of(5, 7));
        check(toList(delete(circular(4), 4)), List.of());
        check(toList(delete(circular(1, 2), 9)), List.of(1, 2));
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
