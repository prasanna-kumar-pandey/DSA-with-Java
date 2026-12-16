/*
 * Problem   : Maximum Product Subarray
 * Sheets    : Striver A2Z #76 (Step 3.3: Hard) · Love Babbar 450 #23 (Array)
 * Practice  : https://leetcode.com/problems/maximum-product-subarray/
 *
 * QUESTION
 * Find the maximum product of a contiguous subarray (values can be negative or zero).
 *
 * APPROACH
 * Keep both the maximum and minimum product ending at i, because a negative number turns the minimum into the maximum: newMax = max(x, x·max, x·min), newMin = min(x, x·max, x·min). (Alternative: the best product is a prefix or suffix product between zeros.)
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q055_MaxProductSubarray.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q055_MaxProductSubarray {
    static long maxProduct(int[] a) {
        long max = a[0], min = a[0], best = a[0];
        for (int i = 1; i < a.length; i++) {
            long x = a[i];
            long hi = Math.max(x, Math.max(x * max, x * min));
            long lo = Math.min(x, Math.min(x * max, x * min));
            max = hi;
            min = lo;
            best = Math.max(best, max);
        }
        return best;
    }

    static long brute(int[] a) { long best = Long.MIN_VALUE; for (int i = 0; i < a.length; i++) { long p = 1; for (int j = i; j < a.length; j++) { p *= a[j]; best = Math.max(best, p); } } return best; }

    public static void main(String[] args) {
        check(maxProduct(new int[]{2, 3, -2, 4}), 6L);
        check(maxProduct(new int[]{-2, 0, -1}), 0L);
        check(maxProduct(new int[]{-2, 3, -4}), 24L);
        check(maxProduct(new int[]{6, -3, -10, 0, 2}), 180L);
        Random r = new Random(12);
        for (int t = 0; t < 300; t++) {
            int[] a = r.ints(r.nextInt(12) + 1, -4, 5).toArray();
            if (maxProduct(a) != brute(a)) throw new AssertionError();
        }
        System.out.println("  300 random tests match the brute force   [OK]");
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
