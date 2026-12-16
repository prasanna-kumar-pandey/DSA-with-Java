/*
 * Problem   : Implement Stack using Deque
 * Sheets    : Love Babbar 450 #293 (Stacks & Queues)
 *
 * QUESTION
 * Implement a stack (and a queue) on top of a deque.
 *
 * APPROACH
 * A deque allows insertion and removal at both ends: a stack uses one end only (addLast/removeLast), a queue adds at one end and removes at the other.
 *
 * COMPLEXITY: O(1) per operation
 *
 * Run: java Q018_StackUsingDeque.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q018_StackUsingDeque {
    static class Stack<T> {
        private final Deque<T> dq = new ArrayDeque<>();
        void push(T x) { dq.addLast(x); }
        T pop() { return dq.removeLast(); }
        T peek() { return dq.peekLast(); }
        int size() { return dq.size(); }
    }

    static class Queue<T> {
        private final Deque<T> dq = new ArrayDeque<>();
        void enqueue(T x) { dq.addLast(x); }
        T dequeue() { return dq.removeFirst(); }
    }

    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(1); s.push(2); s.push(3);
        check(s.pop(), 3);
        check(s.peek(), 2);
        check(s.size(), 2);
        Queue<String> q = new Queue<>();
        q.enqueue("a"); q.enqueue("b");
        check(q.dequeue(), "a");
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
