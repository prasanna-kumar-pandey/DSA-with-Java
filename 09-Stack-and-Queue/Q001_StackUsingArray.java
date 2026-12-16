/*
 * Problem   : Implement Stack using Arrays
 * Sheets    : Striver A2Z #197 (Step 9.1: Learning) · Love Babbar 450 #273 (Stacks & Queues)
 * Practice  : https://takeuforward.org/data-structure/implement-stack-using-array/
 *
 * QUESTION
 * Implement a stack with push, pop, top, size and isEmpty using a fixed-size array.
 *
 * APPROACH
 * Keep an index `top` of the last element (-1 when empty). push: a[++top] = x (check overflow); pop: return a[top--] (check underflow).
 *
 * COMPLEXITY: Every operation O(1); Space O(capacity)
 *
 * Run: java Q001_StackUsingArray.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q001_StackUsingArray {
    static class ArrayStack {
        private final int[] a;
        private int top = -1;
        ArrayStack(int capacity) { a = new int[capacity]; }
        void push(int x) { if (top + 1 == a.length) throw new IllegalStateException("stack overflow"); a[++top] = x; }
        int pop() { if (top < 0) throw new IllegalStateException("stack underflow"); return a[top--]; }
        int top() { if (top < 0) throw new IllegalStateException("empty"); return a[top]; }
        int size() { return top + 1; }
        boolean isEmpty() { return top < 0; }
    }

    public static void main(String[] args) {
        ArrayStack s = new ArrayStack(3);
        s.push(6); s.push(3); s.push(7);
        check(s.top(), 7);
        check(s.size(), 3);
        check(s.pop(), 7);
        check(s.pop(), 3);
        try { s.push(1); s.push(2); s.push(9); } catch (IllegalStateException e) { check(e.getMessage(), "stack overflow"); }
        check(s.isEmpty(), false);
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
