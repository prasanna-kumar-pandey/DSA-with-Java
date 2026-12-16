/*
 * Problem   : Delete all occurrences of a key in DLL
 * Sheets    : Striver A2Z #147 (Step 6.4: Medium Problems of DLL)
 *
 * QUESTION
 * Delete every node with value key from a doubly linked list.
 *
 * APPROACH
 * Walk the list; for each matching node relink its neighbours (update the head if it is the head) and continue from the next node.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q041_DeleteAllOccurrencesDLL.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q041_DeleteAllOccurrencesDLL {
    static class Node { int val; Node prev, next; Node(int v) { val = v; } }

    static Node deleteAll(Node head, int key) {
        Node cur = head;
        while (cur != null) {
            Node next = cur.next;
            if (cur.val == key) {
                if (cur.prev != null) cur.prev.next = next; else head = next;
                if (next != null) next.prev = cur.prev;
            }
            cur = next;
        }
        return head;
    }

    static Node build(int... a) { Node h = null, t = null; for (int x : a) { Node n = new Node(x); if (h == null) h = n; else { t.next = n; n.prev = t; } t = n; } return h; }
    static List<Integer> toList(Node h) { List<Integer> l = new ArrayList<>(); if (h != null && h.prev != null) throw new AssertionError(); for (; h != null; h = h.next) { if (h.next != null && h.next.prev != h) throw new AssertionError(); l.add(h.val); } return l; }

    public static void main(String[] args) {
        check(toList(deleteAll(build(2, 2, 10, 8, 4, 2, 5, 2), 2)), List.of(10, 8, 4, 5));
        check(toList(deleteAll(build(9, 1, 3, 4, 5, 1, 8, 4), 9)), List.of(1, 3, 4, 5, 1, 8, 4));
        check(toList(deleteAll(build(7, 7), 7)), List.of());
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
