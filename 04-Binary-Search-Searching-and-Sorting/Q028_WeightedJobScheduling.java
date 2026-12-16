/*
 * Problem   : Job Scheduling Algo
 * Sheets    : Love Babbar 450 #116 (Searching & Sorting) · Love Babbar 450 #423 (Dynamic Programming)
 *
 * QUESTION
 * Jobs have start, end and profit. Choose non-overlapping jobs (a job may start when another ends) to maximise the total profit.
 *
 * APPROACH
 * Sort by end time. dp[i] = max(dp[i−1], profit[i] + dp[p]) where p is the number of jobs ending at or before job i's start — found by binary search.
 *
 * COMPLEXITY: Time O(n log n), Space O(n)
 *
 * Run: java Q028_WeightedJobScheduling.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q028_WeightedJobScheduling {
    static long jobScheduling(int[][] jobs) {
        int[][] j = jobs.clone();
        Arrays.sort(j, Comparator.comparingInt(x -> x[1]));
        int n = j.length;
        long[] dp = new long[n + 1];
        for (int i = 1; i <= n; i++) {
            int start = j[i - 1][0], lo = 0, hi = i - 1;
            while (lo < hi) { int mid = (lo + hi + 1) / 2; if (j[mid - 1][1] <= start) lo = mid; else hi = mid - 1; }
            dp[i] = Math.max(dp[i - 1], j[i - 1][2] + dp[lo]);
        }
        return dp[n];
    }

    public static void main(String[] args) {
        check(jobScheduling(new int[][]{{1, 2, 50}, {3, 5, 20}, {6, 19, 100}, {2, 100, 200}}), 250L);
        check(jobScheduling(new int[][]{{1, 3, 50}, {2, 4, 10}, {3, 5, 40}, {3, 6, 70}}), 120L);
        check(jobScheduling(new int[][]{{1, 2, 5}, {1, 3, 6}, {1, 4, 4}}), 6L);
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
