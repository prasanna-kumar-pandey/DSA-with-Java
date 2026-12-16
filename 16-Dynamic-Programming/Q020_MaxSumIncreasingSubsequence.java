/*
 * Problem   : Maximum Sum Increasing Subsequence
 * Sheets    : Love Babbar 450 #397 (Dynamic Programming)
 *
 * QUESTION
 * Find the maximum sum of a strictly increasing subsequence.
 *
 * APPROACH
 * LIS-style DP with sums: msis[i] = a[i] + max(msis[j]) over j < i with a[j] < a[i].
 *
 * COMPLEXITY: Time O(n²), Space O(n)
 *
 * Run: java Q020_MaxSumIncreasingSubsequence.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q020_MaxSumIncreasingSubsequence {
    static int maxSumIS(int[] a) {
        int n = a.length, best = 0;
        int[] dp = new int[n];
        for (int i = 0; i < n; i++) {
            dp[i] = a[i];
            for (int j = 0; j < i; j++) if (a[j] < a[i]) dp[i] = Math.max(dp[i], dp[j] + a[i]);
            best = Math.max(best, dp[i]);
        }
        return best;
    }

    public static void main(String[] args) {
        check(maxSumIS(new int[]{1, 101, 2, 3, 100}), 106);
        check(maxSumIS(new int[]{1, 2, 3}), 6);
        check(maxSumIS(new int[]{10, 5, 4, 3}), 10);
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
