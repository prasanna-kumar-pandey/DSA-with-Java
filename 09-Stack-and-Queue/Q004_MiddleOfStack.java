/*
 * Problem   : find the middle element of a stack
 * Sheets    : Love Babbar 450 #276 (Stacks & Queues)
 *
 * QUESTION
 * Design a stack that supports push, pop, findMiddle and deleteMiddle, all in O(1).
 *
 * APPROACH
 * Use a doubly linked list with a pointer to the middle node. On push the middle moves up when the count becomes odd; on pop it moves down when the count becomes even. deleteMiddle unlinks the middle node and moves the pointer accordingly.
 *
 * COMPLEXITY: O(1) per operation
 *
 * Run: java Q004_MiddleOfStack.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q004_MiddleOfStack {
    static class MidStack {
        static class Node { int val; Node prev, next; Node(int v) { val = v; } }
        Node head, mid;                                   // head = top; next goes down the stack
        int count;

        void push(int x) {
            Node n = new Node(x);
            n.next = head;
            if (head != null) head.prev = n;
            head = n;
            count++;
            if (count == 1) mid = n;
            else if (count % 2 == 1) mid = mid.prev;
        }

        int pop() {
            int v = head.val;
            head = head.next;
            if (head != null) head.prev = null;
            count--;
            if (count == 0) mid = null;
            else if (count % 2 == 0) mid = mid.next;
            return v;
        }

        int findMiddle() { return mid.val; }

        void deleteMiddle() {
            Node m = mid;
            if (m.prev != null) m.prev.next = m.next; else head = m.next;
            if (m.next != null) m.next.prev = m.prev;
            count--;
            mid = count == 0 ? null : (count % 2 == 0 ? m.next : m.prev);
        }

        List<Integer> topToBottom() { List<Integer> l = new ArrayList<>(); for (Node c = head; c != null; c = c.next) l.add(c.val); return l; }
    }

    public static void main(String[] args) {
        MidStack s = new MidStack();
        for (int i = 1; i <= 5; i++) s.push(i);           // bottom 1 2 3 4 5 top
        check(s.findMiddle(), 3);
        s.deleteMiddle();
        check(s.topToBottom(), List.of(5, 4, 2, 1));
        check(s.findMiddle(), 2);
        check(s.pop(), 5);
        check(s.findMiddle(), 2);
        s.push(7);
        check(s.findMiddle(), 2);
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
