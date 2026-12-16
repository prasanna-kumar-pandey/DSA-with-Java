/*
 * Problem   : Grid Unique Paths : DP on Grids (DP8)
 * Sheets    : Striver A2Z #390 (Step 16.3: 2D/3D DP and DP on Grids)
 * Practice  : https://leetcode.com/problems/unique-paths/
 *
 * QUESTION
 * Count the paths from the top-left to the bottom-right of an m×n grid moving only right or down.
 *
 * APPROACH
 * dp[i][j] = dp[i−1][j] + dp[i][j−1], first row/column = 1; one row of storage. (Combinatorics: C(m+n−2, m−1).)
 *
 * COMPLEXITY: Time O(m·n), Space O(n)
 *
 * Run: java Q015_UniquePaths.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q015_UniquePaths {
    static long uniquePaths(int m, int n) {
        long[] row = new long[n];
        Arrays.fill(row, 1);
        for (int i = 1; i < m; i++) for (int j = 1; j < n; j++) row[j] += row[j - 1];
        return row[n - 1];
    }

    static long nCr(int n, int r) { long res = 1; for (int i = 1; i <= r; i++) res = res * (n - r + i) / i; return res; }

    public static void main(String[] args) {
        check(uniquePaths(3, 7), 28L);
        check(uniquePaths(3, 2), 3L);
        check(uniquePaths(10, 10), nCr(18, 9));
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
