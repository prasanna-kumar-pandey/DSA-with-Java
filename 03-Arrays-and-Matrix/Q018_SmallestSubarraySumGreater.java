/*
 * Problem   : Smallest Subarray with sum greater than a given value
 * Sheets    : Love Babbar 450 #31 (Array)
 *
 * QUESTION
 * Find the length of the smallest subarray (positive numbers) whose sum is strictly greater than x; 0 if none.
 *
 * APPROACH
 * Sliding window: extend the right end; while the sum exceeds x, record the length and shrink from the left.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q018_SmallestSubarraySumGreater.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q018_SmallestSubarraySumGreater {
    static int smallestSubWithSum(int[] a, int x) {
        int best = Integer.MAX_VALUE, sum = 0;
        for (int l = 0, r = 0; r < a.length; r++) {
            sum += a[r];
            while (sum > x) { best = Math.min(best, r - l + 1); sum -= a[l++]; }
        }
        return best == Integer.MAX_VALUE ? 0 : best;
    }

    public static void main(String[] args) {
        check(smallestSubWithSum(new int[]{1, 4, 45, 6, 0, 19}, 51), 3);
        check(smallestSubWithSum(new int[]{1, 10, 5, 2, 7}, 9), 1);
        check(smallestSubWithSum(new int[]{1, 11, 100, 1, 0, 200, 3, 2, 1, 250}, 280), 4);
        check(smallestSubWithSum(new int[]{1, 2, 4}, 8), 0);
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
