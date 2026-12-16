/*
 * Problem   : Find a Fixed Point (Value equal to index) in a given array
 * Sheets    : Love Babbar 450 #91 (Searching & Sorting)
 *
 * QUESTION
 * In a sorted array of distinct integers find an index i with a[i] == i (0-based), or -1.
 *
 * APPROACH
 * a[i] − i is non-decreasing for distinct sorted integers, so binary search for a zero: if a[mid] < mid go right, if a[mid] > mid go left.
 *
 * COMPLEXITY: Time O(log n), Space O(1)
 *
 * Run: java Q002_FixedPoint.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q002_FixedPoint {
    static int fixedPoint(int[] a) {
        int lo = 0, hi = a.length - 1;
        while (lo <= hi) {
            int mid = (lo + hi) >>> 1;
            if (a[mid] == mid) return mid;
            if (a[mid] < mid) lo = mid + 1; else hi = mid - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        check(fixedPoint(new int[]{-10, -5, 0, 3, 7}), 3);
        check(fixedPoint(new int[]{0, 2, 5, 8, 17}), 0);
        check(fixedPoint(new int[]{-10, -5, 3, 4, 7, 9}), -1);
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
