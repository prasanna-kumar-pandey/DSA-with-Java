/*
 * Problem   : Introduction to DLL, learn about struct, and how is node represented
 * Sheets    : Striver A2Z #128 (Step 6.2: Learn Doubly LinkedList)
 *
 * QUESTION
 * Introduction to the doubly linked list: each node has prev and next pointers. Build one from an array and traverse it forwards and backwards.
 *
 * APPROACH
 * When appending, link both ways: tail.next = node and node.prev = tail. Backward traversal starts at the tail and follows prev.
 *
 * COMPLEXITY: Build O(n), Space O(n)
 *
 * Run: java Q011_DoublyLinkedListIntro.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q011_DoublyLinkedListIntro {
    static class Node {
        int val;
        Node prev, next;
        Node(int v) { val = v; }
    }

    static Node build(int... a) {
        if (a.length == 0) return null;
        Node head = new Node(a[0]), tail = head;
        for (int i = 1; i < a.length; i++) {
            Node n = new Node(a[i]);
            tail.next = n;
            n.prev = tail;
            tail = n;
        }
        return head;
    }

    static List<Integer> forward(Node h) { List<Integer> l = new ArrayList<>(); for (; h != null; h = h.next) l.add(h.val); return l; }
    static List<Integer> backward(Node h) {
        List<Integer> l = new ArrayList<>();
        if (h == null) return l;
        while (h.next != null) h = h.next;
        for (; h != null; h = h.prev) l.add(h.val);
        return l;
    }

    public static void main(String[] args) {
        Node h = build(1, 3, 2, 4);
        check(forward(h), List.of(1, 3, 2, 4));
        check(backward(h), List.of(4, 2, 3, 1));
        check(h.next.prev == h, true);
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
