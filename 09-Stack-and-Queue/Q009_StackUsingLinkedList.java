/*
 * Problem   : Implement stack using Linkedlist
 * Sheets    : Striver A2Z #201 (Step 9.1: Learning)
 * Practice  : https://takeuforward.org/data-structure/implement-stack-using-linked-list/
 *
 * QUESTION
 * Implement a stack with a singly linked list (no capacity limit).
 *
 * APPROACH
 * The head of the list is the top: push creates a node pointing to the old head; pop removes the head.
 *
 * COMPLEXITY: Every operation O(1)
 *
 * Run: java Q009_StackUsingLinkedList.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q009_StackUsingLinkedList {
    static class LinkedStack {
        private static class Node { int val; Node next; Node(int v, Node n) { val = v; next = n; } }
        private Node head;
        private int size;
        void push(int x) { head = new Node(x, head); size++; }
        int pop() { if (head == null) throw new IllegalStateException("empty"); int v = head.val; head = head.next; size--; return v; }
        int top() { return head.val; }
        int size() { return size; }
    }

    public static void main(String[] args) {
        LinkedStack s = new LinkedStack();
        for (int i = 1; i <= 5; i++) s.push(i * 10);
        check(s.top(), 50);
        check(s.pop(), 50);
        check(s.size(), 4);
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
