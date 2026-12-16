/*
 * Problem   : Minimum path sum in Grid (DP 10)
 * Sheets    : Striver A2Z #392 (Step 16.3: 2D/3D DP and DP on Grids)
 * Practice  : https://leetcode.com/problems/minimum-path-sum/
 *
 * QUESTION
 * Find the path from the top-left to the bottom-right (moving right or down) with the minimum sum of cell values.
 *
 * APPROACH
 * dp[i][j] = grid[i][j] + min(dp[i−1][j], dp[i][j−1]), one row of storage.
 *
 * COMPLEXITY: Time O(m·n), Space O(n)
 *
 * Run: java Q019_MinPathSumGrid.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q019_MinPathSumGrid {
    static int minPathSum(int[][] g) {
        int n = g[0].length;
        int[] row = new int[n];
        for (int i = 0; i < g.length; i++)
            for (int j = 0; j < n; j++) {
                if (i == 0 && j == 0) row[j] = g[0][0];
                else if (i == 0) row[j] = row[j - 1] + g[i][j];
                else if (j == 0) row[j] += g[i][j];
                else row[j] = g[i][j] + Math.min(row[j], row[j - 1]);
            }
        return row[n - 1];
    }

    public static void main(String[] args) {
        check(minPathSum(new int[][]{{1, 3, 1}, {1, 5, 1}, {4, 2, 1}}), 7);
        check(minPathSum(new int[][]{{1, 2, 3}, {4, 5, 6}}), 12);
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
