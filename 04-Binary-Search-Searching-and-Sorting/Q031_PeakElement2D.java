/*
 * Problem   : Find Peak Element
 * Sheets    : Striver A2Z #92 (Step 4.2: Applying BS on 2D Arrays)
 * Practice  : https://leetcode.com/problems/find-a-peak-element-ii/
 *
 * QUESTION
 * In an m×n matrix with no two adjacent cells equal, find any cell strictly greater than its four neighbours. Return its [row, col].
 *
 * APPROACH
 * Binary search on columns: for the middle column find the row of its maximum. If the left neighbour is bigger, a peak exists in the left half; if the right neighbour is bigger, in the right half; otherwise this cell is a peak.
 *
 * COMPLEXITY: Time O(m log n), Space O(1)
 *
 * Run: java Q031_PeakElement2D.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q031_PeakElement2D {
    static int[] findPeakGrid(int[][] a) {
        int lo = 0, hi = a[0].length - 1;
        while (lo <= hi) {
            int mid = (lo + hi) / 2, row = 0;
            for (int i = 1; i < a.length; i++) if (a[i][mid] > a[row][mid]) row = i;
            int left = mid > 0 ? a[row][mid - 1] : -1, right = mid < a[0].length - 1 ? a[row][mid + 1] : -1;
            if (a[row][mid] > left && a[row][mid] > right) return new int[]{row, mid};
            if (left > a[row][mid]) hi = mid - 1; else lo = mid + 1;
        }
        return new int[]{-1, -1};
    }

    static boolean isPeak(int[][] a, int r, int c) {
        int v = a[r][c];
        return (r == 0 || a[r - 1][c] < v) && (r == a.length - 1 || a[r + 1][c] < v) && (c == 0 || a[r][c - 1] < v) && (c == a[0].length - 1 || a[r][c + 1] < v);
    }

    public static void main(String[] args) {
        int[][] a = {{1, 4}, {3, 2}};
        int[] p0 = findPeakGrid(a);
        check(isPeak(a, p0[0], p0[1]), true);
        int[][] b = {{10, 20, 15}, {21, 30, 14}, {7, 16, 32}};
        int[] p = findPeakGrid(b);
        check(isPeak(b, p[0], p[1]), true);
        int[][] c = {{1, 2, 3, 4}, {12, 13, 14, 5}, {11, 16, 15, 6}, {10, 9, 8, 7}};
        int[] q = findPeakGrid(c);
        check(isPeak(c, q[0], q[1]), true);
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
