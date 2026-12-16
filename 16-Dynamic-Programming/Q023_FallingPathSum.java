/*
 * Problem   : Minimum/Maximum Falling Path Sum (DP-12)
 * Sheets    : Striver A2Z #394 (Step 16.3: 2D/3D DP and DP on Grids)
 * Practice  : https://leetcode.com/problems/minimum-falling-path-sum/
 *
 * QUESTION
 * Minimum (and maximum) falling path sum in an n×n matrix: start anywhere in the first row, each step go to the next row at column j − 1, j or j + 1.
 *
 * APPROACH
 * dp row by row: dp[j] = m[i][j] + min(prev[j−1], prev[j], prev[j+1]). Answer = min of the last row. Max is symmetric.
 *
 * COMPLEXITY: Time O(n²), Space O(n)
 *
 * Run: java Q023_FallingPathSum.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q023_FallingPathSum {
    static int fallingPath(int[][] m, boolean minimum) {
        int n = m.length;
        int[] prev = m[0].clone();
        for (int i = 1; i < n; i++) {
            int[] cur = new int[n];
            for (int j = 0; j < n; j++) {
                int best = prev[j];
                if (j > 0) best = minimum ? Math.min(best, prev[j - 1]) : Math.max(best, prev[j - 1]);
                if (j < n - 1) best = minimum ? Math.min(best, prev[j + 1]) : Math.max(best, prev[j + 1]);
                cur[j] = m[i][j] + best;
            }
            prev = cur;
        }
        return minimum ? Arrays.stream(prev).min().getAsInt() : Arrays.stream(prev).max().getAsInt();
    }

    public static void main(String[] args) {
        int[][] m = {{2, 1, 3}, {6, 5, 4}, {7, 8, 9}};
        check(fallingPath(m, true), 13);
        check(fallingPath(m, false), 17);
        check(fallingPath(new int[][]{{-19, 57}, {-40, -5}}, true), -59);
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
