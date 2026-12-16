/*
 * Problem   : Implement Stack using Queue
 * Sheets    : Striver A2Z #199 (Step 9.1: Learning) · Love Babbar 450 #292 (Stacks & Queues)
 * Practice  : https://leetcode.com/problems/implement-stack-using-queues/
 *
 * QUESTION
 * Implement a stack using only queue operations.
 *
 * APPROACH
 * Single queue: after offering x, rotate the queue size-1 times (poll and offer back) so x comes to the front. Then pop/top are just poll/peek.
 *
 * COMPLEXITY: push O(n), pop/top O(1)
 *
 * Run: java Q005_StackUsingQueue.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q005_StackUsingQueue {
    static class MyStack {
        private final Queue<Integer> q = new ArrayDeque<>();
        void push(int x) { q.offer(x); for (int i = 1; i < q.size(); i++) q.offer(q.poll()); }
        int pop() { return q.poll(); }
        int top() { return q.peek(); }
        boolean empty() { return q.isEmpty(); }
    }

    public static void main(String[] args) {
        MyStack s = new MyStack();
        s.push(1); s.push(2); s.push(3);
        check(s.top(), 3);
        check(s.pop(), 3);
        check(s.pop(), 2);
        check(s.empty(), false);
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
