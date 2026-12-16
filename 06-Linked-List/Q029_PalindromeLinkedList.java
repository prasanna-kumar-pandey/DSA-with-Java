/*
 * Problem   : Check if LL is palindrome or not
 * Sheets    : Striver A2Z #138 (Step 6.3: Medium Problems of LL) · Love Babbar 450 #143 (LinkedList)
 * Practice  : https://leetcode.com/problems/palindrome-linked-list/
 *
 * QUESTION
 * Check whether a singly linked list is a palindrome.
 *
 * APPROACH
 * Find the middle, reverse the second half, compare the two halves node by node, then reverse the second half back to restore the list. (A stack of values uses O(n) space.)
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q029_PalindromeLinkedList.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q029_PalindromeLinkedList {
    static class Node { int val; Node next; Node(int v) { val = v; } }

    static Node reverse(Node h) { Node p = null; while (h != null) { Node n = h.next; h.next = p; p = h; h = n; } return p; }

    static boolean isPalindrome(Node head) {
        if (head == null || head.next == null) return true;
        Node slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) { slow = slow.next; fast = fast.next.next; }
        Node second = reverse(slow.next);
        boolean ok = true;
        for (Node a = head, b = second; b != null; a = a.next, b = b.next) if (a.val != b.val) { ok = false; break; }
        slow.next = reverse(second);                                    // restore the list
        return ok;
    }

    static Node build(int... a) { Node d = new Node(0), t = d; for (int x : a) { t.next = new Node(x); t = t.next; } return d.next; }
    static List<Integer> toList(Node h) { List<Integer> l = new ArrayList<>(); for (; h != null; h = h.next) l.add(h.val); return l; }

    public static void main(String[] args) {
        check(isPalindrome(build(1, 2, 2, 1)), true);
        check(isPalindrome(build(1, 2)), false);
        check(isPalindrome(build(1, 2, 3, 2, 1)), true);
        Node h = build(1, 2, 3, 2, 1);
        isPalindrome(h);
        check(toList(h), List.of(1, 2, 3, 2, 1));                       // unchanged afterwards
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
