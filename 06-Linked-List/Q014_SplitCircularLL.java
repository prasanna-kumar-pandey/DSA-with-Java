/*
 * Problem   : Split a Circular linked list into two halves.
 * Sheets    : Love Babbar 450 #142 (LinkedList)
 *
 * QUESTION
 * Split a circular linked list into two circular halves (the first half gets the extra node when the length is odd).
 *
 * APPROACH
 * Slow/fast pointers: when fast reaches the last node (or the one before it), slow is at the end of the first half. Close each half into its own circle.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q014_SplitCircularLL.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q014_SplitCircularLL {
    static class Node { int val; Node next; Node(int v) { val = v; } }

    static Node circular(int... a) {
        Node head = new Node(a[0]), t = head;
        for (int i = 1; i < a.length; i++) { t.next = new Node(a[i]); t = t.next; }
        t.next = head;
        return head;
    }

    static List<Integer> toList(Node head) {
        List<Integer> l = new ArrayList<>();
        Node cur = head;
        do { l.add(cur.val); cur = cur.next; } while (cur != head);
        return l;
    }

    static Node[] split(Node head) {
        Node slow = head, fast = head;
        while (fast.next != head && fast.next.next != head) { slow = slow.next; fast = fast.next.next; }
        if (fast.next.next == head) fast = fast.next;
        Node second = slow.next;
        slow.next = head;
        fast.next = second;
        return new Node[]{head, second};
    }

    public static void main(String[] args) {
        Node[] h = split(circular(1, 5, 7));
        check(toList(h[0]), List.of(1, 5));
        check(toList(h[1]), List.of(7));
        h = split(circular(2, 6, 1, 5));
        check(toList(h[0]), List.of(2, 6));
        check(toList(h[1]), List.of(1, 5));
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
