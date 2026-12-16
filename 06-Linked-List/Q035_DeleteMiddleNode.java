/*
 * Problem   : Delete the middle node of LL
 * Sheets    : Striver A2Z #141 (Step 6.3: Medium Problems of LL)
 * Practice  : https://leetcode.com/problems/delete-the-middle-node-of-a-linked-list/
 *
 * QUESTION
 * Delete the middle node (index ⌊n/2⌋, 0-based) of a linked list.
 *
 * APPROACH
 * Start fast two steps ahead (fast = head.next.next) so slow stops just before the middle; then bypass slow.next.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q035_DeleteMiddleNode.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q035_DeleteMiddleNode {
    static class Node { int val; Node next; Node(int v) { val = v; } }

    static Node deleteMiddle(Node head) {
        if (head == null || head.next == null) return null;
        Node slow = head, fast = head.next.next;
        while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
        slow.next = slow.next.next;
        return head;
    }

    static Node build(int... a) { Node d = new Node(0), t = d; for (int x : a) { t.next = new Node(x); t = t.next; } return d.next; }
    static List<Integer> toList(Node h) { List<Integer> l = new ArrayList<>(); for (; h != null; h = h.next) l.add(h.val); return l; }

    public static void main(String[] args) {
        check(toList(deleteMiddle(build(1, 3, 4, 7, 1, 2, 6))), List.of(1, 3, 4, 1, 2, 6));
        check(toList(deleteMiddle(build(1, 2, 3, 4))), List.of(1, 2, 4));
        check(toList(deleteMiddle(build(2, 1))), List.of(2));
        check(toList(deleteMiddle(build(5))), List.of());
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
