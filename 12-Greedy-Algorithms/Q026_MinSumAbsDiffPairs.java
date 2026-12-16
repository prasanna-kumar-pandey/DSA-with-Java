/*
 * Problem   : Minimum sum of absolute difference of pairs of two arrays
 * Sheets    : Love Babbar 450 #238 (Greedy)
 *
 * QUESTION
 * Pair every element of a with one element of b (same size) to minimise Σ |a_i − b_pair(i)|.
 *
 * APPROACH
 * Sort both arrays and pair them index by index (crossing pairs can always be uncrossed without increasing the sum).
 *
 * COMPLEXITY: Time O(n log n), Space O(n)
 *
 * Run: java Q026_MinSumAbsDiffPairs.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q026_MinSumAbsDiffPairs {
    static long findMinSum(int[] a, int[] b) {
        int[] x = a.clone(), y = b.clone();
        Arrays.sort(x);
        Arrays.sort(y);
        long s = 0;
        for (int i = 0; i < x.length; i++) s += Math.abs(x[i] - y[i]);
        return s;
    }

    public static void main(String[] args) {
        check(findMinSum(new int[]{4, 1, 8, 7}, new int[]{2, 3, 6, 5}), 6L);
        check(findMinSum(new int[]{4, 1, 2}, new int[]{2, 4, 1}), 0L);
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
