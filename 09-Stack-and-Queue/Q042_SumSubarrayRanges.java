/*
 * Problem   : Sum of subarray ranges
 * Sheets    : Striver A2Z #219 (Step 9.3: Monotonic Stack/Queue Problems [VVV. Imp])
 * Practice  : https://leetcode.com/problems/sum-of-subarray-ranges/
 *
 * QUESTION
 * Return the sum over all subarrays of (max - min).
 *
 * APPROACH
 * Sum of subarray maximums minus sum of subarray minimums, each computed with the contribution technique and monotonic stacks.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q042_SumSubarrayRanges.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q042_SumSubarrayRanges {
    static long sumOf(int[] a, boolean max) {
        int n = a.length;
        long[] left = new long[n], right = new long[n];
        Deque<Integer> st = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && (max ? a[st.peek()] < a[i] : a[st.peek()] > a[i])) st.pop();
            left[i] = st.isEmpty() ? i + 1 : i - st.peek();
            st.push(i);
        }
        st.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && (max ? a[st.peek()] <= a[i] : a[st.peek()] >= a[i])) st.pop();
            right[i] = st.isEmpty() ? n - i : st.peek() - i;
            st.push(i);
        }
        long s = 0;
        for (int i = 0; i < n; i++) s += a[i] * left[i] * right[i];
        return s;
    }

    static long subArrayRanges(int[] a) { return sumOf(a, true) - sumOf(a, false); }

    public static void main(String[] args) {
        check(subArrayRanges(new int[]{1, 2, 3}), 4L);
        check(subArrayRanges(new int[]{1, 3, 3}), 4L);
        check(subArrayRanges(new int[]{4, -2, -3, 4, 1}), 59L);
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
