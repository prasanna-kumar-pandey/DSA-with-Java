/*
 * Problem   : Implement Min Stack
 * Sheets    : Striver A2Z #204 (Step 9.1: Learning) · Love Babbar 450 #280 (Stacks & Queues)
 * Practice  : https://leetcode.com/problems/min-stack/
 *
 * QUESTION
 * Design a stack that supports push, pop, top and getMin in O(1). Love Babbar asks for O(1) extra space as well.
 *
 * APPROACH
 * Simple: store pairs (value, min so far). O(1) extra space: keep one variable min; when pushing x < min, push the encoded value 2x - min (which is < x) and set min = x. When popping a value below min, it is encoded: the previous min = 2·min - popped. top returns min if the top is encoded.
 *
 * COMPLEXITY: All operations O(1); the encoded version uses O(1) extra space
 *
 * Run: java Q015_MinStack.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q015_MinStack {
    static class MinStackO1 {
        private final Deque<Long> st = new ArrayDeque<>();
        private long min;
        void push(int x) {
            if (st.isEmpty()) { st.push((long) x); min = x; }
            else if (x < min) { st.push(2L * x - min); min = x; }
            else st.push((long) x);
        }
        void pop() {
            long top = st.pop();
            if (top < min) min = 2 * min - top;                // restore the previous minimum
        }
        int top() { long t = st.peek(); return (int) (t < min ? min : t); }
        int getMin() { return (int) min; }
    }

    public static void main(String[] args) {
        MinStackO1 s = new MinStackO1();
        s.push(-2); s.push(0); s.push(-3);
        check(s.getMin(), -3);
        s.pop();
        check(s.top(), 0);
        check(s.getMin(), -2);
        MinStackO1 t = new MinStackO1();
        t.push(Integer.MAX_VALUE); t.push(Integer.MIN_VALUE);
        check(t.getMin(), Integer.MIN_VALUE);
        check(t.top(), Integer.MIN_VALUE);
        t.pop();
        check(t.getMin(), Integer.MAX_VALUE);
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
