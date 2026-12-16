/*
 * Problem   : Largest Divisible Subset|(DP-44)
 * Sheets    : Striver A2Z #426 (Step 16.7: DP on LIS)
 * Practice  : https://leetcode.com/problems/largest-divisible-subset/
 *
 * QUESTION
 * Return the largest subset of distinct positive numbers where every pair (x, y) satisfies x % y == 0 or y % x == 0.
 *
 * APPROACH
 * Sort; then it is LIS where "increasing" means a[i] % a[j] == 0. Track parents to rebuild the subset.
 *
 * COMPLEXITY: Time O(n²), Space O(n)
 *
 * Run: java Q076_LargestDivisibleSubset.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q076_LargestDivisibleSubset {
    static List<Integer> largestDivisibleSubset(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int n = a.length, best = 0;
        int[] dp = new int[n], par = new int[n];
        for (int i = 0; i < n; i++) {
            dp[i] = 1;
            par[i] = -1;
            for (int j = 0; j < i; j++) if (a[i] % a[j] == 0 && dp[j] + 1 > dp[i]) { dp[i] = dp[j] + 1; par[i] = j; }
            if (dp[i] > dp[best]) best = i;
        }
        LinkedList<Integer> res = new LinkedList<>();
        for (int i = best; i >= 0; i = par[i]) res.addFirst(a[i]);
        return res;
    }

    public static void main(String[] args) {
        check(largestDivisibleSubset(new int[]{1, 2, 3}), List.of(1, 2));
        check(largestDivisibleSubset(new int[]{1, 2, 4, 8}), List.of(1, 2, 4, 8));
        check(largestDivisibleSubset(new int[]{1, 16, 7, 8, 4}), List.of(1, 4, 8, 16));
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
