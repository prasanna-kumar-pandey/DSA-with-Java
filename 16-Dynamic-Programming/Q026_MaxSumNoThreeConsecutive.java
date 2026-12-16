/*
 * Problem   : Maximum subsequence sum such that no three are consecutive
 * Sheets    : Love Babbar 450 #400 (Dynamic Programming)
 *
 * QUESTION
 * Find the maximum sum of chosen elements such that no three consecutive elements are all chosen.
 *
 * APPROACH
 * dp[i] = max(dp[i−1] (skip a[i]), dp[i−2] + a[i] (skip a[i−1]), dp[i−3] + a[i−1] + a[i] (skip a[i−2])).
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q026_MaxSumNoThreeConsecutive.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q026_MaxSumNoThreeConsecutive {
    static long maxSumWO3Consec(int[] a) {
        int n = a.length;
        long[] dp = new long[n];
        for (int i = 0; i < n; i++) {
            long skip = i >= 1 ? dp[i - 1] : 0;
            long take1 = a[i] + (i >= 2 ? dp[i - 2] : 0);
            long take2 = i >= 1 ? a[i] + a[i - 1] + (i >= 3 ? dp[i - 3] : 0) : Long.MIN_VALUE;
            dp[i] = Math.max(skip, Math.max(take1, take2));
        }
        return dp[n - 1];
    }

    public static void main(String[] args) {
        check(maxSumWO3Consec(new int[]{1, 2, 3}), 5L);
        check(maxSumWO3Consec(new int[]{3000, 2000, 1000, 3, 10}), 5013L);
        check(maxSumWO3Consec(new int[]{100, 1000, 100, 1000, 1}), 2101L);
        check(maxSumWO3Consec(new int[]{1, 1, 1, 1, 1}), 4L);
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
