/*
 * Problem   : Partition Set Into 2 Subsets With Min Absolute Sum Diff (DP- 16)
 * Sheets    : Striver A2Z #398 (Step 16.4: DP on Subsequences)
 * Practice  : https://leetcode.com/problems/partition-array-into-two-arrays-to-minimize-sum-difference/
 *
 * QUESTION
 * Split the array (non-negative numbers) into two subsets minimising the absolute difference of their sums.
 *
 * APPROACH
 * Compute all reachable subset sums up to total with the subset-sum DP; the best is min over reachable s ≤ total/2 of total − 2s.
 *
 * COMPLEXITY: Time O(n · total), Space O(total)
 *
 * Run: java Q031_MinSubsetSumDifference.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q031_MinSubsetSumDifference {
    static int minDifference(int[] a) {
        int total = Arrays.stream(a).sum();
        boolean[] dp = new boolean[total + 1];
        dp[0] = true;
        for (int x : a) for (int s = total; s >= x; s--) dp[s] |= dp[s - x];
        int best = Integer.MAX_VALUE;
        for (int s = 0; s <= total / 2; s++) if (dp[s]) best = Math.min(best, total - 2 * s);
        return best;
    }

    public static void main(String[] args) {
        check(minDifference(new int[]{1, 6, 11, 5}), 1);
        check(minDifference(new int[]{1, 4}), 3);
        check(minDifference(new int[]{3, 9, 7, 3}), 2);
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
