/*
 * Problem   : Kadane's Algorithm, maximum subarray sum
 * Sheets    : Striver A2Z #55 (Step 3.2: Medium) · Love Babbar 450 #8 (Array) · Love Babbar 450 #13 (Array) · Love Babbar 450 #413 (Dynamic Programming)
 * Practice  : https://leetcode.com/problems/maximum-subarray/
 *
 * QUESTION
 * Find the maximum sum of a contiguous (non-empty) subarray.
 *
 * APPROACH
 * Kadane's algorithm: keep the best sum of a subarray **ending at i**. Either extend the previous one or start fresh: cur = max(a[i], cur + a[i]). The answer is the maximum cur seen. Works when all numbers are negative (answer = largest element).
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q034_KadaneMaxSubarray.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q034_KadaneMaxSubarray {
    static long maxSubarray(int[] a) {
        long cur = a[0], best = a[0];
        for (int i = 1; i < a.length; i++) {
            cur = Math.max(a[i], cur + a[i]);
            best = Math.max(best, cur);
        }
        return best;
    }

    static long brute(int[] a) {
        long best = Long.MIN_VALUE;
        for (int i = 0; i < a.length; i++) { long s = 0; for (int j = i; j < a.length; j++) { s += a[j]; best = Math.max(best, s); } }
        return best;
    }

    public static void main(String[] args) {
        check(maxSubarray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}), 6L);
        check(maxSubarray(new int[]{1}), 1L);
        check(maxSubarray(new int[]{5, 4, -1, 7, 8}), 23L);
        check(maxSubarray(new int[]{-3, -1, -2}), -1L);
        Random r = new Random(4);
        for (int t = 0; t < 300; t++) {
            int[] a = r.ints(r.nextInt(25) + 1, -10, 10).toArray();
            if (maxSubarray(a) != brute(a)) throw new AssertionError();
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
