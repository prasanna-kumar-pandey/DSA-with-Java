/*
 * Problem   : Can we reverse a linked list in less than O(n) ?
 * Sheets    : Love Babbar 450 #151 (LinkedList)
 *
 * QUESTION
 * Can a linked list be reversed in less than O(n) time?
 *
 * APPROACH
 * For a **singly** linked list, no: every one of the n next-pointers must change, so Ω(n) work is unavoidable. For a **doubly** linked list we can avoid touching the nodes: keep head and tail plus a `reversed` flag — "reverse" just swaps head/tail and flips the flag (O(1)), and traversal follows prev instead of next while the flag is set. That is what Java's `Deque.descendingIterator()` style of thinking relies on.
 *
 * COMPLEXITY: Singly: Θ(n). Doubly with a direction flag: O(1) per reversal
 *
 * Run: java Q026_ReverseInLessThanON.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q026_ReverseInLessThanON {
    static class Node { int val; Node prev, next; Node(int v) { val = v; } }

    static class ReversibleList {
        Node head, tail;
        boolean reversed;

        void add(int v) {
            Node n = new Node(v);
            if (head == null) { head = tail = n; return; }
            if (!reversed) { tail.next = n; n.prev = tail; tail = n; }
            else { tail.prev = n; n.next = tail; tail = n; }        // logical end is the physical front
        }

        void reverse() { Node t = head; head = tail; tail = t; reversed = !reversed; }   // O(1)

        List<Integer> toList() {
            List<Integer> l = new ArrayList<>();
            for (Node c = head; c != null; c = reversed ? c.prev : c.next) l.add(c.val);
            return l;
        }
    }

    public static void main(String[] args) {
        ReversibleList l = new ReversibleList();
        for (int i = 1; i <= 5; i++) l.add(i);
        l.reverse();
        check(l.toList(), List.of(5, 4, 3, 2, 1));
        l.add(0);
        check(l.toList(), List.of(5, 4, 3, 2, 1, 0));
        l.reverse();
        check(l.toList(), List.of(0, 1, 2, 3, 4, 5));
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
