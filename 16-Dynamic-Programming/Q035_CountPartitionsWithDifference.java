/*
 * Problem   : Count Partitions with Given Difference (DP – 18)
 * Sheets    : Striver A2Z #400 (Step 16.4: DP on Subsequences)
 * Practice  : https://takeuforward.org/data-structure/count-partitions-with-given-difference-dp-18/
 *
 * QUESTION
 * Count the ways to partition the array into two subsets S1, S2 with S1 − S2 = d (S1 ≥ S2).
 *
 * APPROACH
 * S1 + S2 = total and S1 − S2 = d give S2 = (total − d) / 2, which must be a non-negative integer; then count subsets with that sum.
 *
 * COMPLEXITY: Time O(n · total), Space O(total)
 *
 * Run: java Q035_CountPartitionsWithDifference.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q035_CountPartitionsWithDifference {
    static int countPartitions(int[] a, int d) {
        int total = Arrays.stream(a).sum();
        if (total - d < 0 || (total - d) % 2 == 1) return 0;
        int target = (total - d) / 2;
        long mod = 1_000_000_007;
        long[] dp = new long[target + 1];
        dp[0] = 1;
        for (int x : a) for (int s = target; s >= x; s--) dp[s] = (dp[s] + dp[s - x]) % mod;
        return (int) dp[target];
    }

    public static void main(String[] args) {
        check(countPartitions(new int[]{5, 2, 6, 4}, 3), 1);
        check(countPartitions(new int[]{1, 1, 1, 1}, 0), 6);
        check(countPartitions(new int[]{1, 2}, 10), 0);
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
