/*
 * Problem   : Clone a Linked List with random and next pointer
 * Sheets    : Striver A2Z #153 (Step 6.5: Hard Problems of LL) · Love Babbar 450 #155 (LinkedList)
 * Practice  : https://leetcode.com/problems/copy-list-with-random-pointer/
 *
 * QUESTION
 * Deep-copy a linked list where each node also has a random pointer to any node or null.
 *
 * APPROACH
 * Interleave: insert each copy right after its original (A → A' → B → B'). Then copy.random = original.random.next. Finally separate the two lists. A HashMap original → copy is the simpler O(n)-space version.
 *
 * COMPLEXITY: Time O(n), Space O(1) extra
 *
 * Run: java Q047_CloneRandomList.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q047_CloneRandomList {
    static class Node { int val; Node next, random; Node(int v) { val = v; } }

    static Node copyRandomList(Node head) {
        for (Node cur = head; cur != null; cur = cur.next.next) {
            Node copy = new Node(cur.val);
            copy.next = cur.next;
            cur.next = copy;
        }
        for (Node cur = head; cur != null; cur = cur.next.next)
            cur.next.random = cur.random == null ? null : cur.random.next;
        Node dummy = new Node(0), t = dummy;
        for (Node cur = head; cur != null; cur = cur.next) {
            t.next = cur.next;
            t = t.next;
            cur.next = cur.next.next;                                     // restore the original
        }
        return dummy.next;
    }

    static Node build(int[][] spec) {                                     // {value, randomIndex or -1}
        Node[] nodes = new Node[spec.length];
        for (int i = 0; i < spec.length; i++) nodes[i] = new Node(spec[i][0]);
        for (int i = 0; i < spec.length; i++) {
            if (i + 1 < spec.length) nodes[i].next = nodes[i + 1];
            nodes[i].random = spec[i][1] < 0 ? null : nodes[spec[i][1]];
        }
        return spec.length == 0 ? null : nodes[0];
    }

    static String describe(Node h) {
        List<Node> nodes = new ArrayList<>();
        for (Node c = h; c != null; c = c.next) nodes.add(c);
        StringBuilder sb = new StringBuilder();
        for (Node c : nodes) sb.append('[').append(c.val).append(',').append(c.random == null ? "null" : String.valueOf(nodes.indexOf(c.random))).append(']');
        return sb.toString();
    }

    public static void main(String[] args) {
        Node h = build(new int[][]{{7, -1}, {13, 0}, {11, 4}, {10, 2}, {1, 0}});
        Node copy = copyRandomList(h);
        check(describe(copy), "[7,null][13,0][11,4][10,2][1,0]");
        check(describe(h), "[7,null][13,0][11,4][10,2][1,0]");             // original unchanged
        boolean shared = false;
        for (Node a = h, b = copy; a != null; a = a.next, b = b.next) if (a == b) shared = true;
        check(shared, false);                                               // a real deep copy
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
