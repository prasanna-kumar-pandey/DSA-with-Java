/*
 * Problem   : Burst Balloons|(DP-51)
 * Sheets    : Striver A2Z #433 (Step 16.8: MCM DP | Partition DP)
 * Practice  : https://leetcode.com/problems/burst-balloons/
 *
 * QUESTION
 * Bursting balloon i earns nums[left] · nums[i] · nums[right] (neighbours still present; outside = 1). Maximise the coins.
 *
 * APPROACH
 * Think of the **last** balloon k burst in the open interval (i, j): its neighbours are then i and j. f(i, j) = max over k of f(i, k) + f(k, j) + v[i]·v[k]·v[j], with 1s padded at both ends.
 *
 * COMPLEXITY: Time O(n³), Space O(n²)
 *
 * Run: java Q082_BurstBalloons.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q082_BurstBalloons {
    static int maxCoins(int[] nums) {
        int n = nums.length;
        int[] v = new int[n + 2];
        v[0] = v[n + 1] = 1;
        System.arraycopy(nums, 0, v, 1, n);
        int[][] dp = new int[n + 2][n + 2];
        for (int len = 2; len <= n + 1; len++)
            for (int i = 0; i + len <= n + 1; i++) {
                int j = i + len;
                for (int k = i + 1; k < j; k++) dp[i][j] = Math.max(dp[i][j], dp[i][k] + dp[k][j] + v[i] * v[k] * v[j]);
            }
        return dp[0][n + 1];
    }

    public static void main(String[] args) {
        check(maxCoins(new int[]{3, 1, 5, 8}), 167);
        check(maxCoins(new int[]{1, 5}), 10);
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
