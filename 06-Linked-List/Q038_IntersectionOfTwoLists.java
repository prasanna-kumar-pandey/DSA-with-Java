/*
 * Problem   : Find the intersection point of Y LL
 * Sheets    : Striver A2Z #144 (Step 6.3: Medium Problems of LL) · Love Babbar 450 #137 (LinkedList)
 * Practice  : https://leetcode.com/problems/intersection-of-two-linked-lists/
 *
 * QUESTION
 * Two singly linked lists may merge into a Y shape. Return the first common node, or null.
 *
 * APPROACH
 * Two pointers: walk a through list A then list B, and b through B then A. Both walk lengthA + lengthB steps, so they arrive at the intersection at the same time (or both reach null).
 *
 * COMPLEXITY: Time O(n + m), Space O(1)
 *
 * Run: java Q038_IntersectionOfTwoLists.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q038_IntersectionOfTwoLists {
    static class Node { int val; Node next; Node(int v) { val = v; } }

    static Node intersection(Node headA, Node headB) {
        Node a = headA, b = headB;
        while (a != b) {
            a = a == null ? headB : a.next;
            b = b == null ? headA : b.next;
        }
        return a;
    }

    static Node build(int... a) { Node d = new Node(0), t = d; for (int x : a) { t.next = new Node(x); t = t.next; } return d.next; }
    static Node tail(Node h) { while (h.next != null) h = h.next; return h; }

    public static void main(String[] args) {
        Node common = build(8, 4, 5);
        Node a = build(4, 1), b = build(5, 6, 1);
        tail(a).next = common;
        tail(b).next = common;
        check(intersection(a, b).val, 8);
        check(intersection(build(2, 6, 4), build(1, 5)), null);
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
