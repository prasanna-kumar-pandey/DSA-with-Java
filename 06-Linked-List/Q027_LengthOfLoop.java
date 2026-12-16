/*
 * Problem   : Length of Loop in LL
 * Sheets    : Striver A2Z #137 (Step 6.3: Medium Problems of LL)
 *
 * QUESTION
 * Return the number of nodes in the loop of a linked list (0 if there is no loop).
 *
 * APPROACH
 * Find the meeting point with slow/fast pointers; then walk around from it until you return, counting steps.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q027_LengthOfLoop.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q027_LengthOfLoop {
    static class Node { int val; Node next; Node(int v) { val = v; } }

    static int loopLength(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                int len = 1;
                for (Node cur = slow.next; cur != slow; cur = cur.next) len++;
                return len;
            }
        }
        return 0;
    }

    static Node buildWithCycle(int pos, int... a) {
        Node d = new Node(0), t = d, target = null;
        for (int i = 0; i < a.length; i++) { t.next = new Node(a[i]); t = t.next; if (i == pos) target = t; }
        t.next = target;
        return d.next;
    }

    public static void main(String[] args) {
        check(loopLength(buildWithCycle(1, 25, 14, 19, 33, 10)), 4);
        check(loopLength(buildWithCycle(0, 1, 2, 3)), 3);
        check(loopLength(buildWithCycle(-1, 1, 2)), 0);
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
