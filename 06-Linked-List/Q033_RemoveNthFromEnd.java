/*
 * Problem   : Remove Nth node from the back of the LL
 * Sheets    : Striver A2Z #140 (Step 6.3: Medium Problems of LL) · Love Babbar 450 #160 (LinkedList)
 * Practice  : https://leetcode.com/problems/remove-nth-node-from-end-of-list/
 *
 * QUESTION
 * Remove the n-th node from the end of a list (and, Love Babbar's version, return the value of the n-th node from the end).
 *
 * APPROACH
 * Move a fast pointer n steps ahead of a slow pointer (starting from a dummy node); then move both until fast is at the last node — slow is just before the node to remove.
 *
 * COMPLEXITY: Time O(L), Space O(1)
 *
 * Run: java Q033_RemoveNthFromEnd.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q033_RemoveNthFromEnd {
    static class Node { int val; Node next; Node(int v) { val = v; } }

    static Node removeNthFromEnd(Node head, int n) {
        Node dummy = new Node(0);
        dummy.next = head;
        Node fast = dummy, slow = dummy;
        for (int i = 0; i < n; i++) fast = fast.next;
        while (fast.next != null) { fast = fast.next; slow = slow.next; }
        slow.next = slow.next.next;
        return dummy.next;
    }

    static int nthFromEnd(Node head, int n) {
        Node fast = head, slow = head;
        for (int i = 0; i < n; i++) { if (fast == null) return -1; fast = fast.next; }
        while (fast != null) { fast = fast.next; slow = slow.next; }
        return slow.val;
    }

    static Node build(int... a) { Node d = new Node(0), t = d; for (int x : a) { t.next = new Node(x); t = t.next; } return d.next; }
    static List<Integer> toList(Node h) { List<Integer> l = new ArrayList<>(); for (; h != null; h = h.next) l.add(h.val); return l; }

    public static void main(String[] args) {
        check(toList(removeNthFromEnd(build(1, 2, 3, 4, 5), 2)), List.of(1, 2, 3, 5));
        check(toList(removeNthFromEnd(build(1), 1)), List.of());
        check(toList(removeNthFromEnd(build(1, 2), 2)), List.of(2));
        check(nthFromEnd(build(1, 2, 3, 4, 5, 6, 7, 8, 9), 2), 8);
        check(nthFromEnd(build(10, 5, 100, 5), 5), -1);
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
