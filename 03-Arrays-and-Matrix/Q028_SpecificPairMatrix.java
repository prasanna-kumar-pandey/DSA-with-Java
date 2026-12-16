/*
 * Problem   : Find a specific pair in matrix
 * Sheets    : Love Babbar 450 #43 (Matrix)
 *
 * QUESTION
 * Find the maximum value of mat[c][d] − mat[a][b] over all choices with c > a and d > b.
 *
 * APPROACH
 * Precompute maxFrom[i][j] = maximum of the sub-matrix starting at (i, j) going down-right (from the bottom-right corner). For each (a, b) the best partner is maxFrom[a+1][b+1].
 *
 * COMPLEXITY: Time O(n²), Space O(n²)
 *
 * Run: java Q028_SpecificPairMatrix.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q028_SpecificPairMatrix {
    static int findMaxValue(int[][] m) {
        int n = m.length;
        int[][] mx = new int[n][n];
        int best = Integer.MIN_VALUE;
        mx[n - 1][n - 1] = m[n - 1][n - 1];
        for (int j = n - 2; j >= 0; j--) mx[n - 1][j] = Math.max(m[n - 1][j], mx[n - 1][j + 1]);
        for (int i = n - 2; i >= 0; i--) mx[i][n - 1] = Math.max(m[i][n - 1], mx[i + 1][n - 1]);
        for (int i = n - 2; i >= 0; i--)
            for (int j = n - 2; j >= 0; j--) {
                best = Math.max(best, mx[i + 1][j + 1] - m[i][j]);
                mx[i][j] = Math.max(m[i][j], Math.max(mx[i + 1][j], mx[i][j + 1]));
            }
        return best;
    }

    static int brute(int[][] m) {
        int n = m.length, best = Integer.MIN_VALUE;
        for (int a = 0; a < n; a++) for (int b = 0; b < n; b++) for (int c = a + 1; c < n; c++) for (int d = b + 1; d < n; d++) best = Math.max(best, m[c][d] - m[a][b]);
        return best;
    }

    public static void main(String[] args) {
        int[][] m = {{1, 2, -1, -4, -20}, {-8, -3, 4, 2, 1}, {3, 8, 6, 1, 3}, {-4, -1, 1, 7, -6}, {0, -4, 10, -5, 1}};
        check(findMaxValue(m), 18);
        Random r = new Random(8);
        for (int t = 0; t < 100; t++) {
            int n = 2 + r.nextInt(5);
            int[][] x = new int[n][n];
            for (int[] row : x) for (int j = 0; j < n; j++) row[j] = r.nextInt(41) - 20;
            if (findMaxValue(x) != brute(x)) throw new AssertionError();
        }
        System.out.println("  100 random matrices match the O(n^4) brute force   [OK]");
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
