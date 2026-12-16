/*
 * Problem   : Sort LL
 * Sheets    : Striver A2Z #142 (Step 6.3: Medium Problems of LL) · Love Babbar 450 #138 (LinkedList)
 * Practice  : https://leetcode.com/problems/sort-list/
 *
 * QUESTION
 * Sort a linked list in O(n log n) time.
 *
 * APPROACH
 * Merge sort: split at the middle (slow/fast, cut the link), sort both halves recursively, merge two sorted lists with a dummy node. Merge sort suits linked lists because merging needs no extra array and there is no random access.
 *
 * COMPLEXITY: Time O(n log n), Space O(log n) recursion
 *
 * Run: java Q036_SortLinkedList.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q036_SortLinkedList {
    static class Node { int val; Node next; Node(int v) { val = v; } }

    static Node merge(Node a, Node b) {
        Node d = new Node(0), t = d;
        while (a != null && b != null) {
            if (a.val <= b.val) { t.next = a; a = a.next; } else { t.next = b; b = b.next; }
            t = t.next;
        }
        t.next = a != null ? a : b;
        return d.next;
    }

    static Node sortList(Node head) {
        if (head == null || head.next == null) return head;
        Node slow = head, fast = head.next;
        while (fast != null && fast.next != null) { slow = slow.next; fast = fast.next.next; }
        Node right = slow.next;
        slow.next = null;
        return merge(sortList(head), sortList(right));
    }

    static Node build(int... a) { Node d = new Node(0), t = d; for (int x : a) { t.next = new Node(x); t = t.next; } return d.next; }
    static List<Integer> toList(Node h) { List<Integer> l = new ArrayList<>(); for (; h != null; h = h.next) l.add(h.val); return l; }

    public static void main(String[] args) {
        check(toList(sortList(build(4, 2, 1, 3))), List.of(1, 2, 3, 4));
        check(toList(sortList(build(-1, 5, 3, 4, 0))), List.of(-1, 0, 3, 4, 5));
        check(toList(sortList(null)), List.of());
        Random r = new Random(1);
        int[] big = r.ints(100_000, -1000, 1000).toArray();
        List<Integer> sorted = toList(sortList(build(big)));
        Arrays.sort(big);
        check(sorted.equals(Arrays.stream(big).boxed().toList()), true);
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
