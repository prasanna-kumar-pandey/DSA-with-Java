/*
 * Problem   : Quicksort for Linked Lists.[Very Important]
 * Sheets    : Love Babbar 450 #139 (LinkedList)
 *
 * QUESTION
 * Sort a singly linked list with quicksort.
 *
 * APPROACH
 * Pick the head as pivot and partition the remaining nodes into three lists (< pivot, == pivot, > pivot) by relinking nodes (no new nodes). Sort the outer lists recursively and concatenate.
 *
 * COMPLEXITY: Time O(n log n) average, O(n²) worst; Space O(log n) average recursion
 *
 * Run: java Q010_QuickSortLinkedList.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q010_QuickSortLinkedList {
    static class Node { int val; Node next; Node(int v) { val = v; } }
    static Node build(int... a) { Node d = new Node(0), t = d; for (int x : a) { t.next = new Node(x); t = t.next; } return d.next; }
    static List<Integer> toList(Node h) { List<Integer> l = new ArrayList<>(); for (; h != null; h = h.next) l.add(h.val); return l; }

    static Node quickSort(Node head) {
        if (head == null || head.next == null) return head;
        int p = head.val;
        Node less = new Node(0), equal = new Node(0), more = new Node(0), l = less, e = equal, m = more;
        for (Node cur = head; cur != null; cur = cur.next) {
            if (cur.val < p) { l.next = cur; l = cur; }
            else if (cur.val > p) { m.next = cur; m = cur; }
            else { e.next = cur; e = cur; }
        }
        l.next = null; m.next = null; e.next = null;
        Node left = quickSort(less.next), right = quickSort(more.next);
        e.next = right;
        if (left == null) return equal.next;
        Node t = left;
        while (t.next != null) t = t.next;
        t.next = equal.next;
        return left;
    }

    public static void main(String[] args) {
        check(toList(quickSort(build(30, 3, 4, 20, 5))), List.of(3, 4, 5, 20, 30));
        Random r = new Random(14);
        for (int t = 0; t < 200; t++) {
            int[] a = r.ints(r.nextInt(30), 0, 10).toArray();
            List<Integer> expect = Arrays.stream(a).sorted().boxed().collect(Collectors.toList());
            if (!toList(quickSort(build(a))).equals(expect)) throw new AssertionError();
        }
        System.out.println("  200 random lists sorted correctly   [OK]");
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
