/*
 * Problem   : Min Cost PathProblem
 * Sheets    : Love Babbar 450 #405 (Dynamic Programming)
 *
 * QUESTION
 * Find the minimum cost path from (0, 0) to (m, n) moving right, down or diagonally down-right.
 *
 * APPROACH
 * dp[i][j] = cost[i][j] + min(dp[i−1][j], dp[i][j−1], dp[i−1][j−1]).
 *
 * COMPLEXITY: Time O(m·n), Space O(m·n)
 *
 * Run: java Q034_MinCostPath.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q034_MinCostPath {
    static int minCost(int[][] c, int m, int n) {
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 0; i <= m; i++)
            for (int j = 0; j <= n; j++) {
                int best = i == 0 && j == 0 ? 0 : Integer.MAX_VALUE;
                if (i > 0) best = Math.min(best, dp[i - 1][j]);
                if (j > 0) best = Math.min(best, dp[i][j - 1]);
                if (i > 0 && j > 0) best = Math.min(best, dp[i - 1][j - 1]);
                dp[i][j] = best + c[i][j];
            }
        return dp[m][n];
    }

    public static void main(String[] args) {
        check(minCost(new int[][]{{1, 2, 3}, {4, 8, 2}, {1, 5, 3}}, 2, 2), 8);
        check(minCost(new int[][]{{1, 2}, {3, 4}}, 1, 1), 5);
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
