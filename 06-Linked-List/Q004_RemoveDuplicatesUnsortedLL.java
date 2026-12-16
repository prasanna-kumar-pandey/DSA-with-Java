/*
 * Problem   : Remove Duplicates in a Un-sorted Linked List.
 * Sheets    : Love Babbar 450 #132 (LinkedList)
 *
 * QUESTION
 * Remove duplicates from an unsorted linked list, keeping the first occurrence of every value.
 *
 * APPROACH
 * Keep a HashSet of values seen so far; unlink every node whose value is already in the set.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q004_RemoveDuplicatesUnsortedLL.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q004_RemoveDuplicatesUnsortedLL {
    static class Node { int val; Node next; Node(int v) { val = v; } }
    static Node build(int... a) { Node d = new Node(0), t = d; for (int x : a) { t.next = new Node(x); t = t.next; } return d.next; }
    static List<Integer> toList(Node h) { List<Integer> l = new ArrayList<>(); for (; h != null; h = h.next) l.add(h.val); return l; }

    static Node removeDuplicates(Node head) {
        Set<Integer> seen = new HashSet<>();
        Node prev = null;
        for (Node cur = head; cur != null; cur = cur.next) {
            if (seen.add(cur.val)) prev = cur;
            else prev.next = cur.next;
        }
        return head;
    }

    public static void main(String[] args) {
        check(toList(removeDuplicates(build(5, 2, 2, 4))), List.of(5, 2, 4));
        check(toList(removeDuplicates(build(2, 2, 2, 2, 2))), List.of(2));
        check(toList(removeDuplicates(build(1, 2, 1, 3, 2, 4))), List.of(1, 2, 3, 4));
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
