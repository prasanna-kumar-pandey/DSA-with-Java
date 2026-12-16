/*
 * Problem   : Sort a stack using recursion
 * Sheets    : Striver A2Z #157 (Step 7.1: Get a Strong Hold) · Love Babbar 450 #287 (Stacks & Queues)
 *
 * QUESTION
 * Sort a stack so the largest element is on top, using only recursion (no loops and no other data structure).
 *
 * APPROACH
 * sort(stack): pop the top, sort the rest recursively, then insertSorted(top). insertSorted(x): if the stack is empty or its top ≤ x, push x; otherwise pop the top, insert x recursively, and push the popped value back.
 *
 * COMPLEXITY: Time O(n²), Space O(n) recursion
 *
 * Run: java Q007_SortStackRecursion.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q007_SortStackRecursion {
    static void insertSorted(Deque<Integer> st, int x) {
        if (st.isEmpty() || st.peek() <= x) { st.push(x); return; }
        int top = st.pop();
        insertSorted(st, x);
        st.push(top);
    }

    static void sort(Deque<Integer> st) {
        if (st.isEmpty()) return;
        int top = st.pop();
        sort(st);
        insertSorted(st, top);
    }

    static Deque<Integer> stackOf(int... bottomToTop) { Deque<Integer> st = new ArrayDeque<>(); for (int x : bottomToTop) st.push(x); return st; }

    public static void main(String[] args) {
        Deque<Integer> st = stackOf(11, 2, 32, 3, 41);
        sort(st);
        check(st, "[41, 32, 11, 3, 2]");                       // printed top to bottom
        Deque<Integer> s2 = stackOf(3, 2, 1);
        sort(s2);
        check(s2.peek(), 3);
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
