/*
 * Problem   : Partition Array for Maximum Sum|(DP-54)
 * Sheets    : Striver A2Z #436 (Step 16.8: MCM DP | Partition DP)
 * Practice  : https://leetcode.com/problems/partition-array-for-maximum-sum/
 *
 * QUESTION
 * Partition the array into contiguous parts of length at most k; each part becomes its maximum value. Maximise the total sum.
 *
 * APPROACH
 * dp[i] = best for prefix of length i: try the last part a[i−len..i−1] for len = 1..k: dp[i] = max(dp[i − len] + len · max(part)).
 *
 * COMPLEXITY: Time O(n·k), Space O(n)
 *
 * Run: java Q085_PartitionArrayMaxSum.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q085_PartitionArrayMaxSum {
    static int maxSumAfterPartitioning(int[] a, int k) {
        int n = a.length;
        int[] dp = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            int mx = 0;
            for (int len = 1; len <= k && i - len >= 0; len++) {
                mx = Math.max(mx, a[i - len]);
                dp[i] = Math.max(dp[i], dp[i - len] + mx * len);
            }
        }
        return dp[n];
    }

    public static void main(String[] args) {
        check(maxSumAfterPartitioning(new int[]{1, 15, 7, 9, 2, 5, 10}, 3), 84);
        check(maxSumAfterPartitioning(new int[]{1, 4, 1, 5, 7, 3, 6, 1, 9, 9, 3}, 4), 83);
        check(maxSumAfterPartitioning(new int[]{1}, 1), 1);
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
