/*
 * Problem   : Find minimum in Rotated Sorted Array
 * Sheets    : Striver A2Z #87 (Step 4.1: Learning BS on 1D Arrays)
 * Practice  : https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/
 *
 * QUESTION
 * Find the minimum of a rotated sorted array of distinct values.
 *
 * APPROACH
 * If a[mid] > a[hi] the minimum is to the right of mid; otherwise it is at mid or to the left. Shrink until lo == hi.
 *
 * COMPLEXITY: Time O(log n), Space O(1)
 *
 * Run: java Q021_MinInRotatedSorted.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q021_MinInRotatedSorted {
    static int findMin(int[] a) {
        int lo = 0, hi = a.length - 1;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (a[mid] > a[hi]) lo = mid + 1; else hi = mid;
        }
        return a[lo];
    }

    public static void main(String[] args) {
        check(findMin(new int[]{3, 4, 5, 1, 2}), 1);
        check(findMin(new int[]{4, 5, 6, 7, 0, 1, 2}), 0);
        check(findMin(new int[]{11, 13, 15, 17}), 11);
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
