/*
 * Problem   : Write a Program to Move the last element to Front in a Linked List.
 * Sheets    : Love Babbar 450 #133 (LinkedList)
 *
 * QUESTION
 * Move the last node of a linked list to the front.
 *
 * APPROACH
 * Walk to the second-last node, detach the last node and make it the new head.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q006_MoveLastToFront.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q006_MoveLastToFront {
    static class Node { int val; Node next; Node(int v) { val = v; } }
    static Node build(int... a) { Node d = new Node(0), t = d; for (int x : a) { t.next = new Node(x); t = t.next; } return d.next; }
    static List<Integer> toList(Node h) { List<Integer> l = new ArrayList<>(); for (; h != null; h = h.next) l.add(h.val); return l; }

    static Node moveToFront(Node head) {
        if (head == null || head.next == null) return head;
        Node secLast = head;
        while (secLast.next.next != null) secLast = secLast.next;
        Node last = secLast.next;
        secLast.next = null;
        last.next = head;
        return last;
    }

    public static void main(String[] args) {
        check(toList(moveToFront(build(1, 2, 3, 4, 5))), List.of(5, 1, 2, 3, 4));
        check(toList(moveToFront(build(7))), List.of(7));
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
