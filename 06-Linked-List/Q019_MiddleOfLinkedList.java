/*
 * Problem   : Middle of a LinkedList [TortoiseHare Method]
 * Sheets    : Striver A2Z #132 (Step 6.3: Medium Problems of LL) · Love Babbar 450 #140 (LinkedList)
 * Practice  : https://leetcode.com/problems/middle-of-the-linked-list/
 *
 * QUESTION
 * Return the middle node of a linked list; with two middles return the second one.
 *
 * APPROACH
 * Tortoise and hare: slow moves one step, fast two. When fast reaches the end, slow is at the middle.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q019_MiddleOfLinkedList.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q019_MiddleOfLinkedList {
    static class Node { int val; Node next; Node(int v) { val = v; } }

    static Node middle(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
        return slow;
    }

    static Node build(int... a) { Node d = new Node(0), t = d; for (int x : a) { t.next = new Node(x); t = t.next; } return d.next; }

    public static void main(String[] args) {
        check(middle(build(1, 2, 3, 4, 5)).val, 3);
        check(middle(build(1, 2, 3, 4, 5, 6)).val, 4);
        check(middle(build(7)).val, 7);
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
