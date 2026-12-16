/*
 * Problem   : Check if the array is sorted
 * Sheets    : Striver A2Z #40 (Step 3.1: Easy) · Striver A2Z #457 (Step 3.1: Easy)
 * Practice  : https://leetcode.com/problems/check-if-array-is-sorted-and-rotated/
 *
 * QUESTION
 * Check if an array is sorted in non-decreasing order. Variant (LeetCode 1752): check if it is a sorted array that was rotated some number of positions.
 *
 * APPROACH
 * Sorted: every a[i] ≥ a[i-1]. Rotated-sorted: count the "drops" a[i] > a[(i+1) % n] around the circle; a sorted-and-rotated array has at most one drop.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q005_CheckSorted.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q005_CheckSorted {
    static boolean isSorted(int[] a) {
        for (int i = 1; i < a.length; i++) if (a[i] < a[i - 1]) return false;
        return true;
    }

    static boolean isSortedRotated(int[] a) {
        int drops = 0, n = a.length;
        for (int i = 0; i < n; i++) if (a[i] > a[(i + 1) % n]) drops++;
        return drops <= 1;
    }

    public static void main(String[] args) {
        check(isSorted(new int[]{1, 2, 2, 3, 3, 4}), true);
        check(isSorted(new int[]{1, 2, 1, 3, 4}), false);
        check(isSortedRotated(new int[]{3, 4, 5, 1, 2}), true);
        check(isSortedRotated(new int[]{2, 1, 3, 4}), false);
        check(isSortedRotated(new int[]{1, 1, 1}), true);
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
