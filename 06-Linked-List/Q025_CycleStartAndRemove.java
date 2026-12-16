/*
 * Problem   : Find the starting point in LL
 * Sheets    : Striver A2Z #136 (Step 6.3: Medium Problems of LL) · Love Babbar 450 #129 (LinkedList) · Love Babbar 450 #130 (LinkedList)
 * Practice  : https://leetcode.com/problems/linked-list-cycle-ii/
 *
 * QUESTION
 * Return the node where a cycle begins (null if there is none), and remove the loop so the list becomes linear.
 *
 * APPROACH
 * After slow and fast meet, move one pointer back to the head and advance both one step at a time: they meet at the cycle start (distance head→start equals distance meeting point→start modulo the cycle length). To remove the loop, find the node whose next is the start (walk around the cycle) and set its next to null.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q025_CycleStartAndRemove.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q025_CycleStartAndRemove {
    static class Node { int val; Node next; Node(int v) { val = v; } }

    static Node cycleStart(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                slow = head;
                while (slow != fast) { slow = slow.next; fast = fast.next; }
                return slow;
            }
        }
        return null;
    }

    static void removeLoop(Node head) {
        Node start = cycleStart(head);
        if (start == null) return;
        Node cur = start;
        while (cur.next != start) cur = cur.next;
        cur.next = null;
    }

    static Node buildWithCycle(int pos, int... a) {
        Node d = new Node(0), t = d, target = null;
        for (int i = 0; i < a.length; i++) { t.next = new Node(a[i]); t = t.next; if (i == pos) target = t; }
        t.next = target;
        return d.next;
    }
    static List<Integer> toList(Node h) { List<Integer> l = new ArrayList<>(); for (; h != null; h = h.next) l.add(h.val); return l; }

    public static void main(String[] args) {
        check(cycleStart(buildWithCycle(1, 3, 2, 0, -4)).val, 2);
        check(cycleStart(buildWithCycle(0, 1, 2)).val, 1);
        check(cycleStart(buildWithCycle(-1, 1)), null);
        Node h = buildWithCycle(2, 1, 3, 4, 5, 6);
        removeLoop(h);
        check(toList(h), List.of(1, 3, 4, 5, 6));
        Node whole = buildWithCycle(0, 1, 2, 3);
        removeLoop(whole);
        check(toList(whole), List.of(1, 2, 3));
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
