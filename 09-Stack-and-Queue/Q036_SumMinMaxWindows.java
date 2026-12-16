/*
 * Problem   : Sum of minimum and maximum elements of all subarrays of size “k”.
 * Sheets    : Love Babbar 450 #307 (Stacks & Queues)
 *
 * QUESTION
 * Return the sum of (minimum + maximum) over all windows of size k.
 *
 * APPROACH
 * Two monotonic deques of indexes: one decreasing (front = window maximum) and one increasing (front = window minimum). Each index is pushed and popped once.
 *
 * COMPLEXITY: Time O(n), Space O(k)
 *
 * Run: java Q036_SumMinMaxWindows.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q036_SumMinMaxWindows {
    static long sumKWindowMinMax(int[] a, int k) {
        Deque<Integer> mx = new ArrayDeque<>(), mn = new ArrayDeque<>();
        long sum = 0;
        for (int i = 0; i < a.length; i++) {
            while (!mx.isEmpty() && a[mx.peekLast()] <= a[i]) mx.pollLast();
            while (!mn.isEmpty() && a[mn.peekLast()] >= a[i]) mn.pollLast();
            mx.offer(i);
            mn.offer(i);
            if (mx.peek() <= i - k) mx.poll();
            if (mn.peek() <= i - k) mn.poll();
            if (i >= k - 1) sum += a[mx.peek()] + a[mn.peek()];
        }
        return sum;
    }

    public static void main(String[] args) {
        check(sumKWindowMinMax(new int[]{2, 5, -1, 7, -3, -1, -2}, 4), 18L);
        check(sumKWindowMinMax(new int[]{1, 2, 3}, 1), 12L);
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
