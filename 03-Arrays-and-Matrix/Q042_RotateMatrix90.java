/*
 * Problem   : Rotate Matrix by 90 degrees
 * Sheets    : Striver A2Z #63 (Step 3.2: Medium) · Love Babbar 450 #44 (Matrix)
 * Practice  : https://leetcode.com/problems/rotate-image/
 *
 * QUESTION
 * Rotate an n×n matrix by 90 degrees clockwise in place.
 *
 * APPROACH
 * Transpose (swap a[i][j] with a[j][i] for j > i), then reverse every row. For anticlockwise: transpose and reverse every column.
 *
 * COMPLEXITY: Time O(n²), Space O(1)
 *
 * Run: java Q042_RotateMatrix90.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q042_RotateMatrix90 {
    static void rotateClockwise(int[][] a) {
        int n = a.length;
        for (int i = 0; i < n; i++)
            for (int j = i + 1; j < n; j++) { int t = a[i][j]; a[i][j] = a[j][i]; a[j][i] = t; }
        for (int[] row : a)
            for (int l = 0, r = n - 1; l < r; l++, r--) { int t = row[l]; row[l] = row[r]; row[r] = t; }
    }

    static void rotateAnticlockwise(int[][] a) {
        int n = a.length;
        for (int i = 0; i < n; i++)
            for (int j = i + 1; j < n; j++) { int t = a[i][j]; a[i][j] = a[j][i]; a[j][i] = t; }
        for (int c = 0; c < n; c++)
            for (int l = 0, r = n - 1; l < r; l++, r--) { int t = a[l][c]; a[l][c] = a[r][c]; a[r][c] = t; }
    }

    public static void main(String[] args) {
        int[][] a = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        rotateClockwise(a);
        check(a, new int[][]{{7, 4, 1}, {8, 5, 2}, {9, 6, 3}});
        int[][] b = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        rotateAnticlockwise(b);
        check(b, new int[][]{{3, 6, 9}, {2, 5, 8}, {1, 4, 7}});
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
