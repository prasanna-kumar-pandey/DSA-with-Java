/*
 * Problem   : Introduction to LinkedList, learn about struct, and how is node represented
 * Sheets    : Striver A2Z #123 (Step 6.1: Learn 1D LinkedList)
 *
 * QUESTION
 * Introduction to linked lists: define a node, convert an array to a linked list, and print it.
 *
 * APPROACH
 * A node has data and a reference to the next node; the list is accessed through its head. Build by keeping a tail pointer and attaching new nodes. Compare with arrays: arrays have contiguous memory and O(1) indexing; lists grow without copying and insert/delete in O(1) at a known position.
 *
 * COMPLEXITY: Build O(n), Space O(n)
 *
 * Run: java Q001_LinkedListIntro.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q001_LinkedListIntro {
    static class Node {
        int data;
        Node next;
        Node(int data) { this.data = data; }
        Node(int data, Node next) { this.data = data; this.next = next; }
    }

    static Node arrayToList(int[] a) {
        Node dummy = new Node(0), tail = dummy;
        for (int x : a) { tail.next = new Node(x); tail = tail.next; }
        return dummy.next;
    }

    static String print(Node head) {
        StringBuilder sb = new StringBuilder();
        for (Node cur = head; cur != null; cur = cur.next) sb.append(cur.data).append(" -> ");
        return sb.append("null").toString();
    }

    public static void main(String[] args) {
        Node head = arrayToList(new int[]{2, 5, 8, 7});
        check(print(head), "2 -> 5 -> 8 -> 7 -> null");
        check(head.next.data, 5);
        check(print(arrayToList(new int[]{})), "null");
        Node manual = new Node(1, new Node(2, new Node(3)));
        check(print(manual), "1 -> 2 -> 3 -> null");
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
