/*
 * Problem   : Minimum Cost to Cut the Stick|(DP-50)
 * Sheets    : Striver A2Z #432 (Step 16.8: MCM DP | Partition DP)
 * Practice  : https://leetcode.com/problems/minimum-cost-to-cut-a-stick/
 *
 * QUESTION
 * A stick of length n must be cut at given positions; each cut costs the current stick length. Find the minimum total cost.
 *
 * APPROACH
 * Sort the cuts and add 0 and n at the ends. f(i, j) = min over cuts k between i and j of c[j] − c[i] + f(i, k) + f(k, j) — partition DP.
 *
 * COMPLEXITY: Time O(m³), Space O(m²)
 *
 * Run: java Q081_MinCostCutStick.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q081_MinCostCutStick {
    static int minCost(int n, int[] cutsIn) {
        int m = cutsIn.length;
        int[] c = new int[m + 2];
        System.arraycopy(cutsIn, 0, c, 1, m);
        c[m + 1] = n;
        Arrays.sort(c);
        int[][] dp = new int[m + 2][m + 2];
        for (int len = 2; len <= m + 1; len++)
            for (int i = 0; i + len <= m + 1; i++) {
                int j = i + len;
                dp[i][j] = Integer.MAX_VALUE;
                for (int k = i + 1; k < j; k++) dp[i][j] = Math.min(dp[i][j], c[j] - c[i] + dp[i][k] + dp[k][j]);
            }
        return dp[0][m + 1];
    }

    public static void main(String[] args) {
        check(minCost(7, new int[]{1, 3, 4, 5}), 16);
        check(minCost(9, new int[]{5, 6, 1, 4, 2}), 22);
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
