/*
 * Problem   : Sort a LL of 0's 1's and 2's by changing links
 * Sheets    : Striver A2Z #143 (Step 6.3: Medium Problems of LL) · Love Babbar 450 #154 (LinkedList)
 *
 * QUESTION
 * Sort a linked list of 0s, 1s and 2s by changing links (not values).
 *
 * APPROACH
 * Three dummy lists for 0, 1 and 2. Detach each node into its list, then connect zero-tail → one-head (or two-head if no ones) and one-tail → two-head, ending with null.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q037_SortZeroOneTwoLL.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q037_SortZeroOneTwoLL {
    static class Node { int val; Node next; Node(int v) { val = v; } }

    static Node sort012(Node head) {
        Node[] dummy = {new Node(0), new Node(0), new Node(0)};
        Node[] tail = dummy.clone();
        for (Node cur = head; cur != null; cur = cur.next) { tail[cur.val].next = cur; tail[cur.val] = cur; }
        tail[2].next = null;
        tail[1].next = dummy[2].next;
        tail[0].next = dummy[1].next != null ? dummy[1].next : dummy[2].next;
        return dummy[0].next;
    }

    static Node build(int... a) { Node d = new Node(0), t = d; for (int x : a) { t.next = new Node(x); t = t.next; } return d.next; }
    static List<Integer> toList(Node h) { List<Integer> l = new ArrayList<>(); for (; h != null; h = h.next) l.add(h.val); return l; }

    public static void main(String[] args) {
        check(toList(sort012(build(1, 2, 2, 1, 2, 0, 2, 2))), List.of(0, 1, 1, 2, 2, 2, 2, 2));
        check(toList(sort012(build(2, 2, 0, 0))), List.of(0, 0, 2, 2));
        check(toList(sort012(build(1))), List.of(1));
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
