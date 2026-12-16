/*
 * Problem   : Add 2 numbers in LL
 * Sheets    : Striver A2Z #146 (Step 6.3: Medium Problems of LL) · Love Babbar 450 #135 (LinkedList)
 * Practice  : https://leetcode.com/problems/add-two-numbers/
 *
 * QUESTION
 * (a) LeetCode: two numbers are stored in reverse order (units digit first); return their sum as a list in the same order. (b) GFG / Love Babbar: digits are stored most significant first.
 *
 * APPROACH
 * (a) Walk both lists together with a carry, creating a node for each digit sum % 10; append a final carry. (b) Reverse both lists, apply (a), reverse the result (or use two stacks).
 *
 * COMPLEXITY: Time O(n + m), Space O(1) apart from the output
 *
 * Run: java Q040_AddTwoNumbers.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q040_AddTwoNumbers {
    static class Node { int val; Node next; Node(int v) { val = v; } }

    static Node addReversed(Node a, Node b) {
        Node d = new Node(0), t = d;
        int carry = 0;
        while (a != null || b != null || carry != 0) {
            int s = carry + (a != null ? a.val : 0) + (b != null ? b.val : 0);
            t.next = new Node(s % 10);
            t = t.next;
            carry = s / 10;
            if (a != null) a = a.next;
            if (b != null) b = b.next;
        }
        return d.next;
    }

    static Node reverse(Node h) { Node p = null; while (h != null) { Node n = h.next; h.next = p; p = h; h = n; } return p; }

    static Node addForward(Node a, Node b) { return reverse(addReversed(reverse(a), reverse(b))); }

    static Node build(int... a) { Node d = new Node(0), t = d; for (int x : a) { t.next = new Node(x); t = t.next; } return d.next; }
    static List<Integer> toList(Node h) { List<Integer> l = new ArrayList<>(); for (; h != null; h = h.next) l.add(h.val); return l; }

    public static void main(String[] args) {
        check(toList(addReversed(build(2, 4, 3), build(5, 6, 4))), List.of(7, 0, 8));            // 342 + 465 = 807
        check(toList(addReversed(build(9, 9, 9, 9, 9, 9, 9), build(9, 9, 9, 9))), List.of(8, 9, 9, 9, 0, 0, 0, 1));
        check(toList(addForward(build(4, 5), build(3, 4, 5))), List.of(3, 9, 0));                // 45 + 345 = 390
        check(toList(addForward(build(9, 9), build(1))), List.of(1, 0, 0));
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
