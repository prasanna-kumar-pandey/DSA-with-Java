/*
 * Problem   : Matrix Chain Multiplication|(DP-48)
 * Sheets    : Striver A2Z #430 (Step 16.8: MCM DP | Partition DP) · Striver A2Z #431 (Step 16.8: MCM DP | Partition DP) · Love Babbar 450 #384 (Dynamic Programming)
 * Practice  : https://takeuforward.org/dynamic-programming/striver-dp-series-dynamic-programming-problems/#
 *
 * QUESTION
 * Matrices A1..An have dimensions arr[i−1] × arr[i]. Find the minimum number of scalar multiplications to compute their product (memoised and bottom-up).
 *
 * APPROACH
 * f(i, j) = min over k in [i, j) of f(i, k) + f(k+1, j) + arr[i−1]·arr[k]·arr[j]; f(i, i) = 0. Bottom-up fills by increasing chain length (or i from n−1 down, j from i+1 up).
 *
 * COMPLEXITY: Time O(n³), Space O(n²)
 *
 * Run: java Q080_MatrixChainMultiplication.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q080_MatrixChainMultiplication {
    static int memo(int[] a, int i, int j, int[][] dp) {
        if (i == j) return 0;
        if (dp[i][j] != -1) return dp[i][j];
        int best = Integer.MAX_VALUE;
        for (int k = i; k < j; k++) best = Math.min(best, memo(a, i, k, dp) + memo(a, k + 1, j, dp) + a[i - 1] * a[k] * a[j]);
        return dp[i][j] = best;
    }

    static int bottomUp(int[] a) {
        int n = a.length;
        int[][] dp = new int[n][n];
        for (int i = n - 1; i >= 1; i--)
            for (int j = i + 1; j < n; j++) {
                dp[i][j] = Integer.MAX_VALUE;
                for (int k = i; k < j; k++) dp[i][j] = Math.min(dp[i][j], dp[i][k] + dp[k + 1][j] + a[i - 1] * a[k] * a[j]);
            }
        return dp[1][n - 1];
    }

    public static void main(String[] args) {
        int[] a = {40, 20, 30, 10, 30};
        int[][] dp = new int[a.length][a.length];
        for (int[] row : dp) Arrays.fill(row, -1);
        check(memo(a, 1, a.length - 1, dp), 26000);
        check(bottomUp(a), 26000);
        check(bottomUp(new int[]{10, 20, 30}), 6000);
        check(bottomUp(new int[]{1, 2, 3, 4, 3}), 30);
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
