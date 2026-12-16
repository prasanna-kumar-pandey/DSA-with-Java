/*
 * Problem   : Search in a 2 D matrix
 * Sheets    : Striver A2Z #91 (Step 4.2: Applying BS on 2D Arrays) · Striver A2Z #459 (Step 4.2: Applying BS on 2D Arrays) · Love Babbar 450 #38 (Matrix)
 * Practice  : https://leetcode.com/problems/search-a-2d-matrix/
 *
 * QUESTION
 * (a) Each row is sorted and the first element of a row is greater than the last of the previous row: search target. (b) Rows and columns are each sorted (Love Babbar / LeetCode 240): search target.
 *
 * APPROACH
 * (a) Treat the matrix as one sorted array of length n·m: index k → (k / m, k % m), plain binary search. (b) Staircase search from the top-right: if the value is too big move left, too small move down.
 *
 * COMPLEXITY: (a) O(log(n·m)); (b) O(n + m); Space O(1)
 *
 * Run: java Q029_Search2DMatrix.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q029_Search2DMatrix {
    static boolean searchFullySorted(int[][] a, int target) {
        int n = a.length, m = a[0].length, lo = 0, hi = n * m - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            int v = a[mid / m][mid % m];
            if (v == target) return true;
            if (v < target) lo = mid + 1; else hi = mid - 1;
        }
        return false;
    }

    static boolean searchRowColSorted(int[][] a, int target) {
        int i = 0, j = a[0].length - 1;
        while (i < a.length && j >= 0) {
            if (a[i][j] == target) return true;
            if (a[i][j] > target) j--; else i++;
        }
        return false;
    }

    public static void main(String[] args) {
        int[][] a = {{1, 3, 5, 7}, {10, 11, 16, 20}, {23, 30, 34, 60}};
        check(searchFullySorted(a, 3), true);
        check(searchFullySorted(a, 13), false);
        int[][] b = {{1, 4, 7, 11, 15}, {2, 5, 8, 12, 19}, {3, 6, 9, 16, 22}, {10, 13, 14, 17, 24}, {18, 21, 23, 26, 30}};
        check(searchRowColSorted(b, 5), true);
        check(searchRowColSorted(b, 20), false);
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
