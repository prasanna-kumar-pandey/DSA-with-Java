/*
 * Problem   : Detect a loop in LL
 * Sheets    : Striver A2Z #135 (Step 6.3: Medium Problems of LL) · Love Babbar 450 #128 (LinkedList)
 * Practice  : https://leetcode.com/problems/linked-list-cycle/
 *
 * QUESTION
 * Determine whether a linked list has a cycle.
 *
 * APPROACH
 * Floyd's algorithm: slow moves 1 step, fast 2 steps. In a cycle, fast gains one node per step, so they must meet; without a cycle fast reaches null. (A HashSet of visited nodes uses O(n) space.)
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q023_DetectCycle.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q023_DetectCycle {
    static class Node { int val; Node next; Node(int v) { val = v; } }

    static boolean hasCycle(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    static Node buildWithCycle(int pos, int... a) {        // tail links to index pos (-1 = no cycle)
        Node d = new Node(0), t = d, target = null;
        for (int i = 0; i < a.length; i++) { t.next = new Node(a[i]); t = t.next; if (i == pos) target = t; }
        t.next = target;
        return d.next;
    }

    public static void main(String[] args) {
        check(hasCycle(buildWithCycle(1, 3, 2, 0, -4)), true);
        check(hasCycle(buildWithCycle(0, 1, 2)), true);
        check(hasCycle(buildWithCycle(-1, 1, 2, 3)), false);
        check(hasCycle(null), false);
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
