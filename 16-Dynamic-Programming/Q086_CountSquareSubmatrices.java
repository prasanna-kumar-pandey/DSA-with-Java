/*
 * Problem   : Count Square Submatrices with All Ones|(DP-56)
 * Sheets    : Striver A2Z #438 (Step 16.9: DP on Squares) · Love Babbar 450 #403 (Dynamic Programming)
 * Practice  : https://leetcode.com/problems/count-square-submatrices-with-all-ones/
 *
 * QUESTION
 * Count the square submatrices with all ones; also return the side of the largest such square (Love Babbar #403).
 *
 * APPROACH
 * dp[i][j] = side of the largest all-ones square with bottom-right corner (i, j) = 1 + min(top, left, top-left) when the cell is 1. The number of squares ending at (i, j) is dp[i][j]; sum them; the maximum is the largest side.
 *
 * COMPLEXITY: Time O(m·n), Space O(m·n)
 *
 * Run: java Q086_CountSquareSubmatrices.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q086_CountSquareSubmatrices {
    static int[] countAndLargest(int[][] m) {
        int r = m.length, c = m[0].length, total = 0, best = 0;
        int[][] dp = new int[r][c];
        for (int i = 0; i < r; i++) for (int j = 0; j < c; j++) {
            if (m[i][j] == 0) continue;
            dp[i][j] = (i == 0 || j == 0) ? 1 : 1 + Math.min(dp[i - 1][j], Math.min(dp[i][j - 1], dp[i - 1][j - 1]));
            total += dp[i][j];
            best = Math.max(best, dp[i][j]);
        }
        return new int[]{total, best};
    }

    public static void main(String[] args) {
        check(countAndLargest(new int[][]{{0, 1, 1, 1}, {1, 1, 1, 1}, {0, 1, 1, 1}}), new int[]{15, 3});
        check(countAndLargest(new int[][]{{1, 0, 1}, {1, 1, 0}, {1, 1, 0}}), new int[]{7, 2});
        check(countAndLargest(new int[][]{{0, 0}, {0, 0}}), new int[]{0, 0});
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
