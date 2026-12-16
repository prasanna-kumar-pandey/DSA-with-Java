/*
 * Problem   : Add 1 to a number represented by LL
 * Sheets    : Striver A2Z #145 (Step 6.3: Medium Problems of LL) · Love Babbar 450 #134 (LinkedList)
 *
 * QUESTION
 * A number is stored as a linked list, most significant digit first. Add 1 to it.
 *
 * APPROACH
 * Recursion returns the carry from the tail: add the carry to the current digit, keep digit % 10, return digit / 10. If a carry remains at the head, prepend a node 1. (Alternatively reverse, add, reverse back.)
 *
 * COMPLEXITY: Time O(n), Space O(n) recursion
 *
 * Run: java Q039_AddOneToList.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q039_AddOneToList {
    static class Node { int val; Node next; Node(int v) { val = v; } }

    static int carryFrom(Node node) {
        if (node == null) return 1;                                       // the 1 we add
        int sum = node.val + carryFrom(node.next);
        node.val = sum % 10;
        return sum / 10;
    }

    static Node addOne(Node head) {
        int carry = carryFrom(head);
        if (carry == 0) return head;
        Node n = new Node(carry);
        n.next = head;
        return n;
    }

    static Node build(int... a) { Node d = new Node(0), t = d; for (int x : a) { t.next = new Node(x); t = t.next; } return d.next; }
    static List<Integer> toList(Node h) { List<Integer> l = new ArrayList<>(); for (; h != null; h = h.next) l.add(h.val); return l; }

    public static void main(String[] args) {
        check(toList(addOne(build(4, 5, 6))), List.of(4, 5, 7));
        check(toList(addOne(build(1, 2, 9))), List.of(1, 3, 0));
        check(toList(addOne(build(9, 9, 9))), List.of(1, 0, 0, 0));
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
