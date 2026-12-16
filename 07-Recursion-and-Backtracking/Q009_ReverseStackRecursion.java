/*
 * Problem   : Reverse a stack using recursion
 * Sheets    : Striver A2Z #158 (Step 7.1: Get a Strong Hold) · Love Babbar 450 #285 (Stacks & Queues) · Love Babbar 450 #286 (Stacks & Queues)
 *
 * QUESTION
 * Reverse a stack using recursion only. (This needs "insert at the bottom of a stack", which is Love Babbar's problem #285.)
 *
 * APPROACH
 * insertAtBottom(x): if empty push x; else pop the top, insert x at the bottom recursively, push the top back. reverse(stack): pop the top, reverse the rest, insert the popped element at the bottom.
 *
 * COMPLEXITY: Time O(n²), Space O(n) recursion
 *
 * Run: java Q009_ReverseStackRecursion.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q009_ReverseStackRecursion {
    static void insertAtBottom(Deque<Integer> st, int x) {
        if (st.isEmpty()) { st.push(x); return; }
        int top = st.pop();
        insertAtBottom(st, x);
        st.push(top);
    }

    static void reverse(Deque<Integer> st) {
        if (st.isEmpty()) return;
        int top = st.pop();
        reverse(st);
        insertAtBottom(st, top);
    }

    static Deque<Integer> stackOf(int... bottomToTop) { Deque<Integer> st = new ArrayDeque<>(); for (int x : bottomToTop) st.push(x); return st; }

    public static void main(String[] args) {
        Deque<Integer> st = stackOf(1, 2, 3, 4);                // 4 is on top
        reverse(st);
        check(st, "[1, 2, 3, 4]");                              // now 1 is on top
        Deque<Integer> s2 = stackOf(5, 6);
        insertAtBottom(s2, 9);
        check(s2, "[6, 5, 9]");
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
