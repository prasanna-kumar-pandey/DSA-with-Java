/*
 * Problem   : Smallest sum contiguous subarray
 * Sheets    : Love Babbar 450 #414 (Dynamic Programming)
 *
 * QUESTION
 * Find the smallest sum of a contiguous subarray.
 *
 * APPROACH
 * Kadane's algorithm with min instead of max: cur = min(a[i], cur + a[i]).
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q046_SmallestSumSubarray.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q046_SmallestSumSubarray {
    static int smallestSumSubarray(int[] a) {
        int best = Integer.MAX_VALUE, cur = 0;
        for (int x : a) { cur = Math.min(x, cur + x); best = Math.min(best, cur); }
        return best;
    }

    public static void main(String[] args) {
        check(smallestSumSubarray(new int[]{3, -4, 2, -3, -1, 7, -5}), -6);
        check(smallestSumSubarray(new int[]{2, 6, 8, 1, 4}), 1);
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
