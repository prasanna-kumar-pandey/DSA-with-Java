/*
 * Problem   : Rotate a LL
 * Sheets    : Striver A2Z #151 (Step 6.5: Hard Problems of LL)
 * Practice  : https://leetcode.com/problems/rotate-list/description/
 *
 * QUESTION
 * Rotate a linked list to the right by k places.
 *
 * APPROACH
 * Find the length and the tail; k %= length. Make the list circular (tail.next = head), walk length - k steps to the new tail, cut after it.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q045_RotateList.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q045_RotateList {
    static class Node { int val; Node next; Node(int v) { val = v; } }

    static Node rotateRight(Node head, int k) {
        if (head == null || head.next == null) return head;
        int len = 1;
        Node tail = head;
        while (tail.next != null) { tail = tail.next; len++; }
        k %= len;
        if (k == 0) return head;
        tail.next = head;
        Node newTail = head;
        for (int i = 1; i < len - k; i++) newTail = newTail.next;
        Node newHead = newTail.next;
        newTail.next = null;
        return newHead;
    }

    static Node build(int... a) { Node d = new Node(0), t = d; for (int x : a) { t.next = new Node(x); t = t.next; } return d.next; }
    static List<Integer> toList(Node h) { List<Integer> l = new ArrayList<>(); for (; h != null; h = h.next) l.add(h.val); return l; }

    public static void main(String[] args) {
        check(toList(rotateRight(build(1, 2, 3, 4, 5), 2)), List.of(4, 5, 1, 2, 3));
        check(toList(rotateRight(build(0, 1, 2), 4)), List.of(2, 0, 1));
        check(toList(rotateRight(build(1, 2), 2)), List.of(1, 2));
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
