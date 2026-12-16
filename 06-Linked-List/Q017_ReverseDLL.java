/*
 * Problem   : Reverse a DLL
 * Sheets    : Striver A2Z #131 (Step 6.2: Learn Doubly LinkedList) · Love Babbar 450 #145 (LinkedList)
 * Practice  : https://takeuforward.org/data-structure/reverse-a-doubly-linked-list/
 *
 * QUESTION
 * Reverse a doubly linked list in place.
 *
 * APPROACH
 * For every node swap its prev and next pointers; the last node visited becomes the new head. (Using a stack of values is O(n) extra space.)
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q017_ReverseDLL.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q017_ReverseDLL {
    static class Node { int val; Node prev, next; Node(int v) { val = v; } }

    static Node reverse(Node head) {
        Node cur = head, last = null;
        while (cur != null) {
            Node t = cur.prev;
            cur.prev = cur.next;
            cur.next = t;
            last = cur;
            cur = cur.prev;                    // prev now holds the old next
        }
        return last;
    }

    static Node build(int... a) { Node h = null, t = null; for (int x : a) { Node n = new Node(x); if (h == null) h = n; else { t.next = n; n.prev = t; } t = n; } return h; }
    static List<Integer> toList(Node h) { List<Integer> l = new ArrayList<>(); if (h != null && h.prev != null) throw new AssertionError(); for (; h != null; h = h.next) { if (h.next != null && h.next.prev != h) throw new AssertionError(); l.add(h.val); } return l; }

    public static void main(String[] args) {
        check(toList(reverse(build(3, 4, 5))), List.of(5, 4, 3));
        check(toList(reverse(build(75, 122, 59, 196))), List.of(196, 59, 122, 75));
        check(toList(reverse(build(1))), List.of(1));
        check(toList(reverse(null)), List.of());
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
