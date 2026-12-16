/*
 * Problem   : Implement queue using Linkedlist
 * Sheets    : Striver A2Z #202 (Step 9.1: Learning)
 * Practice  : https://takeuforward.org/data-structure/implement-queue-using-linked-list/
 *
 * QUESTION
 * Implement a queue with a singly linked list.
 *
 * APPROACH
 * Keep head (front) and tail (rear) pointers: enqueue appends at the tail, dequeue removes the head; reset the tail when the queue becomes empty.
 *
 * COMPLEXITY: Every operation O(1)
 *
 * Run: java Q011_QueueUsingLinkedList.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q011_QueueUsingLinkedList {
    static class LinkedQueue {
        private static class Node { int val; Node next; Node(int v) { val = v; } }
        private Node head, tail;
        private int size;
        void offer(int x) { Node n = new Node(x); if (tail == null) head = tail = n; else { tail.next = n; tail = n; } size++; }
        int poll() { if (head == null) return -1; int v = head.val; head = head.next; if (head == null) tail = null; size--; return v; }
        int size() { return size; }
    }

    public static void main(String[] args) {
        LinkedQueue q = new LinkedQueue();
        q.offer(2); q.offer(3);
        check(q.poll(), 2);
        q.offer(4);
        check(q.poll(), 3);
        check(q.poll(), 4);
        check(q.poll(), -1);
        q.offer(9);
        check(q.size(), 1);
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
