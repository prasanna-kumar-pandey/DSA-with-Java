/*
 * Problem   : Kth smallest element in a row-column wise sorted matrix
 * Sheets    : Love Babbar 450 #45 (Matrix)
 *
 * QUESTION
 * Find the k-th smallest element of an n×n matrix with sorted rows and columns.
 *
 * APPROACH
 * Binary search on the value: count(x) = number of elements ≤ x, found in O(n) by walking from the bottom-left corner. The smallest x with count(x) ≥ k is the answer.
 *
 * COMPLEXITY: Time O(n · log(max − min)), Space O(1)
 *
 * Run: java Q030_KthSmallestSortedMatrix.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q030_KthSmallestSortedMatrix {
    static int countLE(int[][] m, int x) {
        int n = m.length, r = n - 1, c = 0, cnt = 0;
        while (r >= 0 && c < n) {
            if (m[r][c] <= x) { cnt += r + 1; c++; } else r--;
        }
        return cnt;
    }

    static int kthSmallest(int[][] m, int k) {
        int n = m.length, lo = m[0][0], hi = m[n - 1][n - 1];
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (countLE(m, mid) >= k) hi = mid; else lo = mid + 1;
        }
        return lo;
    }

    public static void main(String[] args) {
        int[][] m = {{10, 20, 30, 40}, {15, 25, 35, 45}, {24, 29, 37, 48}, {32, 33, 39, 50}};
        check(kthSmallest(m, 3), 20);
        check(kthSmallest(m, 7), 30);
        int[] all = Arrays.stream(m).flatMapToInt(Arrays::stream).sorted().toArray();
        for (int k = 1; k <= 16; k++) if (kthSmallest(m, k) != all[k - 1]) throw new AssertionError(k);
        System.out.println("  every k from 1 to 16 matches the sorted order   [OK]");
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
