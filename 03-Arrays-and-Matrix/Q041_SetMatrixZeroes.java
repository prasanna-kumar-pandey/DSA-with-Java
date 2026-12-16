/*
 * Problem   : Set Matrix Zeros
 * Sheets    : Striver A2Z #62 (Step 3.2: Medium)
 * Practice  : https://leetcode.com/problems/set-matrix-zeroes/
 *
 * QUESTION
 * If a cell of an m×n matrix is 0, set its entire row and column to 0, in place.
 *
 * APPROACH
 * Use the first row and first column as markers (plus one flag for column 0). Pass 1: mark row i and column j when a[i][j] == 0. Pass 2: fill zeros for the inner cells from the markers. Finally handle the first row and first column. O(m + n) extra space with two boolean arrays is the simpler version.
 *
 * COMPLEXITY: Time O(m·n), Space O(1)
 *
 * Run: java Q041_SetMatrixZeroes.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q041_SetMatrixZeroes {
    static void setZeroes(int[][] a) {
        int m = a.length, n = a[0].length;
        boolean col0 = false;
        for (int i = 0; i < m; i++) {
            if (a[i][0] == 0) col0 = true;
            for (int j = 1; j < n; j++) if (a[i][j] == 0) { a[i][0] = 0; a[0][j] = 0; }
        }
        for (int i = 1; i < m; i++)
            for (int j = 1; j < n; j++)
                if (a[i][0] == 0 || a[0][j] == 0) a[i][j] = 0;
        if (a[0][0] == 0) for (int j = 0; j < n; j++) a[0][j] = 0;
        if (col0) for (int i = 0; i < m; i++) a[i][0] = 0;
    }

    public static void main(String[] args) {
        int[][] a = {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
        setZeroes(a);
        check(a, new int[][]{{1, 0, 1}, {0, 0, 0}, {1, 0, 1}});
        int[][] b = {{0, 1, 2, 0}, {3, 4, 5, 2}, {1, 3, 1, 5}};
        setZeroes(b);
        check(b, new int[][]{{0, 0, 0, 0}, {0, 4, 5, 0}, {0, 3, 1, 0}});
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
