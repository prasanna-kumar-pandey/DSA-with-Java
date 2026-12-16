/*
 * Problem   : Target Sum (DP – 21)
 * Sheets    : Striver A2Z #403 (Step 16.4: DP on Subsequences)
 * Practice  : https://leetcode.com/problems/target-sum/
 *
 * QUESTION
 * Assign + or − to every number so the expression equals target. Count the ways.
 *
 * APPROACH
 * If P is the set with +, then sum(P) − (total − sum(P)) = target, so sum(P) = (total + target) / 2 → count subsets with that sum (same as count partitions with difference).
 *
 * COMPLEXITY: Time O(n · total), Space O(total)
 *
 * Run: java Q041_TargetSum.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q041_TargetSum {
    static int findTargetSumWays(int[] a, int target) {
        int total = Arrays.stream(a).sum();
        if (Math.abs(target) > total || (total + target) % 2 == 1) return 0;
        int s = (total + target) / 2;
        int[] dp = new int[s + 1];
        dp[0] = 1;
        for (int x : a) for (int v = s; v >= x; v--) dp[v] += dp[v - x];
        return dp[s];
    }

    public static void main(String[] args) {
        check(findTargetSumWays(new int[]{1, 1, 1, 1, 1}, 3), 5);
        check(findTargetSumWays(new int[]{1}, 1), 1);
        check(findTargetSumWays(new int[]{1, 0}, 1), 2);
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
