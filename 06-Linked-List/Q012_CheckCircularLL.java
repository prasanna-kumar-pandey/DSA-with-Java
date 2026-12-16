/*
 * Problem   : Check if a linked list is a circular linked list.
 * Sheets    : Love Babbar 450 #141 (LinkedList)
 *
 * QUESTION
 * Check whether a linked list is circular (the last node points back to the head).
 *
 * APPROACH
 * Walk from head.next; if we reach the head again it is circular, if we reach null it is not.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q012_CheckCircularLL.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q012_CheckCircularLL {
    static class Node { int val; Node next; Node(int v) { val = v; } }

    static boolean isCircular(Node head) {
        if (head == null) return true;
        Node cur = head.next;
        while (cur != null && cur != head) cur = cur.next;
        return cur == head;
    }

    public static void main(String[] args) {
        Node a = new Node(1), b = new Node(2), c = new Node(3);
        a.next = b; b.next = c;
        check(isCircular(a), false);
        c.next = a;
        check(isCircular(a), true);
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
