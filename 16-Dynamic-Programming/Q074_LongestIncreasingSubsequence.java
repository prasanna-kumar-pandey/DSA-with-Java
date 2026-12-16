/*
 * Problem   : Longest Increasing Subsequence |(DP-41)
 * Sheets    : Striver A2Z #423 (Step 16.7: DP on LIS) · Striver A2Z #425 (Step 16.7: DP on LIS) · Love Babbar 450 #394 (Dynamic Programming)
 * Practice  : https://leetcode.com/problems/longest-increasing-subsequence/
 *
 * QUESTION
 * Return the length of the longest strictly increasing subsequence — with the O(n²) DP and with binary search in O(n log n).
 *
 * APPROACH
 * DP: lis[i] = 1 + max lis[j] for j < i with a[j] < a[i]. Binary search: tails[k] = the smallest possible tail of an increasing subsequence of length k + 1; for each x replace the first tail ≥ x (lower bound) or append.
 *
 * COMPLEXITY: O(n²) DP; O(n log n) binary search; Space O(n)
 *
 * Run: java Q074_LongestIncreasingSubsequence.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q074_LongestIncreasingSubsequence {
    static int lisDp(int[] a) {
        int[] dp = new int[a.length];
        int best = 0;
        for (int i = 0; i < a.length; i++) {
            dp[i] = 1;
            for (int j = 0; j < i; j++) if (a[j] < a[i]) dp[i] = Math.max(dp[i], dp[j] + 1);
            best = Math.max(best, dp[i]);
        }
        return best;
    }

    static int lisBinarySearch(int[] a) {
        int[] tails = new int[a.length];
        int len = 0;
        for (int x : a) {
            int lo = 0, hi = len;
            while (lo < hi) { int mid = (lo + hi) / 2; if (tails[mid] < x) lo = mid + 1; else hi = mid; }
            tails[lo] = x;
            if (lo == len) len++;
        }
        return len;
    }

    public static void main(String[] args) {
        check(lisDp(new int[]{10, 9, 2, 5, 3, 7, 101, 18}), 4);
        check(lisBinarySearch(new int[]{10, 9, 2, 5, 3, 7, 101, 18}), 4);
        check(lisBinarySearch(new int[]{0, 1, 0, 3, 2, 3}), 4);
        check(lisBinarySearch(new int[]{7, 7, 7, 7}), 1);
        Random r = new Random(3);
        for (int t = 0; t < 300; t++) {
            int[] a = r.ints(r.nextInt(30), 0, 20).toArray();
            if (lisDp(a) != lisBinarySearch(a)) throw new AssertionError();
        }
        System.out.println("  300 random arrays: both methods agree   [OK]");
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
