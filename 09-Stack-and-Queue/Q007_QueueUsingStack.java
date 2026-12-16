/*
 * Problem   : Implement Queue using Stack
 * Sheets    : Striver A2Z #200 (Step 9.1: Learning) · Love Babbar 450 #295 (Stacks & Queues)
 * Practice  : https://leetcode.com/problems/implement-queue-using-stacks/
 *
 * QUESTION
 * Implement a FIFO queue using two stacks.
 *
 * APPROACH
 * Push to the "in" stack. For pop/peek, if the "out" stack is empty, move everything from in to out (this reverses the order). Each element is moved at most once → amortised O(1).
 *
 * COMPLEXITY: Amortised O(1) per operation
 *
 * Run: java Q007_QueueUsingStack.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q007_QueueUsingStack {
    static class MyQueue {
        private final Deque<Integer> in = new ArrayDeque<>(), out = new ArrayDeque<>();
        void push(int x) { in.push(x); }
        private void shift() { if (out.isEmpty()) while (!in.isEmpty()) out.push(in.pop()); }
        int pop() { shift(); return out.pop(); }
        int peek() { shift(); return out.peek(); }
        boolean empty() { return in.isEmpty() && out.isEmpty(); }
    }

    public static void main(String[] args) {
        MyQueue q = new MyQueue();
        q.push(1); q.push(2);
        check(q.peek(), 1);
        check(q.pop(), 1);
        q.push(3);
        check(q.pop(), 2);
        check(q.pop(), 3);
        check(q.empty(), true);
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
