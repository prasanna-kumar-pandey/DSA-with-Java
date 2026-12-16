/*
 * Problem   : Largest rectangular sub-matrix whose sum is 0
 * Sheets    : Love Babbar 450 #433 (Dynamic Programming)
 *
 * QUESTION
 * Find the area of the largest rectangular sub-matrix whose elements sum to 0.
 *
 * APPROACH
 * Fix a pair of rows (top, bottom) and compress the columns into an array of column sums. The longest zero-sum subarray of that array (prefix sums + HashMap of first occurrence) gives the widest zero rectangle for those rows.
 *
 * COMPLEXITY: Time O(R² · C), Space O(C)
 *
 * Run: java Q062_LargestZeroSumSubmatrix.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q062_LargestZeroSumSubmatrix {
    static int largestZeroArea(int[][] m) {
        int R = m.length, C = m[0].length, best = 0;
        for (int top = 0; top < R; top++) {
            int[] col = new int[C];
            for (int bot = top; bot < R; bot++) {
                for (int c = 0; c < C; c++) col[c] += m[bot][c];
                Map<Integer, Integer> first = new HashMap<>();
                first.put(0, -1);
                int sum = 0;
                for (int c = 0; c < C; c++) {
                    sum += col[c];
                    Integer f = first.putIfAbsent(sum, c);
                    if (f != null) best = Math.max(best, (c - f) * (bot - top + 1));
                }
            }
        }
        return best;
    }

    static int brute(int[][] m) {
        int R = m.length, C = m[0].length, best = 0;
        for (int a = 0; a < R; a++) for (int b = a; b < R; b++) for (int c = 0; c < C; c++) for (int d = c; d < C; d++) {
            int s = 0;
            for (int i = a; i <= b; i++) for (int j = c; j <= d; j++) s += m[i][j];
            if (s == 0) best = Math.max(best, (b - a + 1) * (d - c + 1));
        }
        return best;
    }

    public static void main(String[] args) {
        check(largestZeroArea(new int[][]{{9, 7, 16, 5}, {1, -6, -7, 3}, {1, 8, 7, 9}, {7, -2, 0, 10}}), 6);
        Random r = new Random(21);
        for (int t = 0; t < 200; t++) {
            int[][] m = new int[1 + r.nextInt(5)][1 + r.nextInt(5)];
            for (int[] row : m) for (int j = 0; j < row.length; j++) row[j] = r.nextInt(5) - 2;
            if (largestZeroArea(m) != brute(m)) throw new AssertionError();
        }
        System.out.println("  200 random matrices match the brute force   [OK]");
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
