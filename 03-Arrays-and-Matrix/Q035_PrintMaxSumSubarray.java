/*
 * Problem   : Print the subarray with maximum sum
 * Sheets    : Striver A2Z #56 (Step 3.2: Medium)
 * Practice  : https://takeuforward.org/data-structure/kadanes-algorithm-maximum-subarray-sum-in-an-array/
 *
 * QUESTION
 * Print the subarray (start and end index, and the elements) that has the maximum sum.
 *
 * APPROACH
 * Kadane's algorithm while remembering where the current run started: when we start fresh at i, set start = i; when cur beats best, store (start, i).
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q035_PrintMaxSumSubarray.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q035_PrintMaxSumSubarray {
    static int[] bestRange(int[] a) {
        long cur = 0, best = Long.MIN_VALUE;
        int start = 0, bs = 0, be = 0;
        for (int i = 0; i < a.length; i++) {
            if (cur <= 0) { cur = a[i]; start = i; }
            else cur += a[i];
            if (cur > best) { best = cur; bs = start; be = i; }
        }
        return new int[]{bs, be};
    }

    public static void main(String[] args) {
        int[] a = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        int[] r = bestRange(a);
        check(r, new int[]{3, 6});
        check(Arrays.copyOfRange(a, r[0], r[1] + 1), new int[]{4, -1, 2, 1});
        check(bestRange(new int[]{-5, -2, -7}), new int[]{1, 1});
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
