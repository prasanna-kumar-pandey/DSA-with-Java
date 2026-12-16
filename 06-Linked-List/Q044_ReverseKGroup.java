/*
 * Problem   : Reverse LL in group of given size K
 * Sheets    : Striver A2Z #150 (Step 6.5: Hard Problems of LL) · Love Babbar 450 #127 (LinkedList)
 * Practice  : https://leetcode.com/problems/reverse-nodes-in-k-group/
 *
 * QUESTION
 * Reverse the nodes of a list k at a time. LeetCode leaves a final group of fewer than k nodes as it is; GFG (Love Babbar) reverses the last partial group too.
 *
 * APPROACH
 * Process groups from a dummy node: check that k nodes remain (LeetCode version), reverse those k nodes with the usual three pointers, connect the previous group's tail to the new group head, and move on.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q044_ReverseKGroup.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q044_ReverseKGroup {
    static class Node { int val; Node next; Node(int v) { val = v; } }

    static Node reverseKGroup(Node head, int k, boolean reverseLastPartial) {
        Node dummy = new Node(0);
        dummy.next = head;
        Node groupPrev = dummy;
        while (true) {
            Node kth = groupPrev;
            int count = 0;
            while (count < k && kth.next != null) { kth = kth.next; count++; }
            if (count == 0 || (count < k && !reverseLastPartial)) break;
            Node groupNext = kth.next, prev = groupNext, cur = groupPrev.next;
            while (cur != groupNext) { Node n = cur.next; cur.next = prev; prev = cur; cur = n; }
            Node oldFirst = groupPrev.next;
            groupPrev.next = kth;
            groupPrev = oldFirst;
            if (count < k) break;
        }
        return dummy.next;
    }

    static Node build(int... a) { Node d = new Node(0), t = d; for (int x : a) { t.next = new Node(x); t = t.next; } return d.next; }
    static List<Integer> toList(Node h) { List<Integer> l = new ArrayList<>(); for (; h != null; h = h.next) l.add(h.val); return l; }

    public static void main(String[] args) {
        check(toList(reverseKGroup(build(1, 2, 3, 4, 5), 2, false)), List.of(2, 1, 4, 3, 5));
        check(toList(reverseKGroup(build(1, 2, 3, 4, 5), 3, false)), List.of(3, 2, 1, 4, 5));
        check(toList(reverseKGroup(build(1, 2, 2, 4, 5, 6, 7, 8), 4, true)), List.of(4, 2, 2, 1, 8, 7, 6, 5));
        check(toList(reverseKGroup(build(1, 2, 3, 4, 5), 3, true)), List.of(3, 2, 1, 5, 4));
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
