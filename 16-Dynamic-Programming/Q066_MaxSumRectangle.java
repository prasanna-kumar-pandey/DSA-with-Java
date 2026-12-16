/*
 * Problem   : Maximum sum rectangle in a 2D matrix
 * Sheets    : Love Babbar 450 #435 (Dynamic Programming)
 *
 * QUESTION
 * Find the maximum sum of any rectangular sub-matrix.
 *
 * APPROACH
 * Fix the left and right columns, accumulate each row's sum between them into an array, and run Kadane on it to find the best top/bottom rows.
 *
 * COMPLEXITY: Time O(C² · R), Space O(R)
 *
 * Run: java Q066_MaxSumRectangle.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q066_MaxSumRectangle {
    static int maximumSumRectangle(int[][] m) {
        int R = m.length, C = m[0].length, best = Integer.MIN_VALUE;
        for (int l = 0; l < C; l++) {
            int[] rows = new int[R];
            for (int r = l; r < C; r++) {
                for (int i = 0; i < R; i++) rows[i] += m[i][r];
                int cur = 0;
                for (int x : rows) { cur = Math.max(x, cur + x); best = Math.max(best, cur); }
            }
        }
        return best;
    }

    public static void main(String[] args) {
        check(maximumSumRectangle(new int[][]{{1, 2, -1, -4, -20}, {-8, -3, 4, 2, 1}, {3, 8, 10, 1, 3}, {-4, -1, 1, 7, -6}}), 29);
        check(maximumSumRectangle(new int[][]{{-1, -2}, {-3, -4}}), -1);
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
