/*
 * Problem   : Matrix Median
 * Sheets    : Striver A2Z #93 (Step 4.2: Applying BS on 2D Arrays) · Love Babbar 450 #39 (Matrix)
 *
 * QUESTION
 * An n×m matrix (n·m odd) has every row sorted. Find the median of all its elements.
 *
 * APPROACH
 * Binary search on the value: for a candidate x, count elements ≤ x by an upper-bound search in every row. The median is the smallest x whose count > (n·m)/2.
 *
 * COMPLEXITY: Time O(n log m · log(range)), Space O(1)
 *
 * Run: java Q033_MatrixMedian.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q033_MatrixMedian {
    static int countLE(int[] row, int x) {
        int lo = 0, hi = row.length - 1, ans = row.length;
        while (lo <= hi) {
            int mid = (lo + hi) / 2;
            if (row[mid] > x) { ans = mid; hi = mid - 1; } else lo = mid + 1;
        }
        return ans;
    }

    static int median(int[][] a) {
        int lo = Integer.MAX_VALUE, hi = Integer.MIN_VALUE;
        for (int[] r : a) { lo = Math.min(lo, r[0]); hi = Math.max(hi, r[r.length - 1]); }
        int need = a.length * a[0].length / 2;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2, cnt = 0;
            for (int[] r : a) cnt += countLE(r, mid);
            if (cnt <= need) lo = mid + 1; else hi = mid - 1;
        }
        return lo;
    }

    public static void main(String[] args) {
        check(median(new int[][]{{1, 3, 5}, {2, 6, 9}, {3, 6, 9}}), 5);
        check(median(new int[][]{{1}, {2}, {3}}), 2);
        check(median(new int[][]{{1, 3, 8}, {2, 3, 4}, {1, 2, 5}}), 3);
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
