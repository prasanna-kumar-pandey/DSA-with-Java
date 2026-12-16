/*
 * Problem   : Partition Equal Subset Sum (DP- 15)
 * Sheets    : Striver A2Z #397 (Step 16.4: DP on Subsequences) · Love Babbar 450 #418 (Dynamic Programming)
 * Practice  : https://leetcode.com/problems/partition-equal-subset-sum/
 *
 * QUESTION
 * Can the array be split into two subsets with equal sums?
 *
 * APPROACH
 * The total must be even; then it is subset sum with target = total / 2.
 *
 * COMPLEXITY: Time O(n · sum), Space O(sum)
 *
 * Run: java Q029_PartitionEqualSubsetSum.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q029_PartitionEqualSubsetSum {
    static boolean canPartition(int[] a) {
        int total = Arrays.stream(a).sum();
        if (total % 2 == 1) return false;
        boolean[] dp = new boolean[total / 2 + 1];
        dp[0] = true;
        for (int x : a) for (int s = total / 2; s >= x; s--) dp[s] |= dp[s - x];
        return dp[total / 2];
    }

    public static void main(String[] args) {
        check(canPartition(new int[]{1, 5, 11, 5}), true);
        check(canPartition(new int[]{1, 2, 3, 5}), false);
        check(canPartition(new int[]{1, 3, 5}), false);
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
