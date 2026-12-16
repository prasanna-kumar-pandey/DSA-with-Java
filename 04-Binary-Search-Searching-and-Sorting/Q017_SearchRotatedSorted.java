/*
 * Problem   : Search in Rotated Sorted Array I
 * Sheets    : Striver A2Z #85 (Step 4.1: Learning BS on 1D Arrays) · Love Babbar 450 #92 (Searching & Sorting)
 * Practice  : https://leetcode.com/problems/search-in-rotated-sorted-array/
 *
 * QUESTION
 * A sorted array of distinct values was rotated at an unknown pivot. Find the index of target or -1.
 *
 * APPROACH
 * At every step one half [lo, mid] or [mid, hi] is sorted. If the left half is sorted and target lies inside it, go left, otherwise go right — and symmetrically for the right half.
 *
 * COMPLEXITY: Time O(log n), Space O(1)
 *
 * Run: java Q017_SearchRotatedSorted.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q017_SearchRotatedSorted {
    static int search(int[] a, int target) {
        int lo = 0, hi = a.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (a[mid] == target) return mid;
            if (a[lo] <= a[mid]) {
                if (a[lo] <= target && target < a[mid]) hi = mid - 1; else lo = mid + 1;
            } else {
                if (a[mid] < target && target <= a[hi]) lo = mid + 1; else hi = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        check(search(new int[]{4, 5, 6, 7, 0, 1, 2}, 0), 4);
        check(search(new int[]{4, 5, 6, 7, 0, 1, 2}, 3), -1);
        check(search(new int[]{1}, 0), -1);
        check(search(new int[]{5, 1, 3}, 5), 0);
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
