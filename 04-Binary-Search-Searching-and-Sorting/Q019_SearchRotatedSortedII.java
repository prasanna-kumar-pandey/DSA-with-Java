/*
 * Problem   : Search in Rotated Sorted Array II
 * Sheets    : Striver A2Z #86 (Step 4.1: Learning BS on 1D Arrays)
 * Practice  : https://leetcode.com/problems/search-in-rotated-sorted-array-ii/
 *
 * QUESTION
 * Same as before but the array may contain duplicates; return whether target exists.
 *
 * APPROACH
 * Duplicates break the "which half is sorted" test when a[lo] == a[mid] == a[hi]; in that case shrink both ends (lo++, hi--). Otherwise same logic. Worst case becomes O(n) (all equal).
 *
 * COMPLEXITY: Time O(log n) average, O(n) worst; Space O(1)
 *
 * Run: java Q019_SearchRotatedSortedII.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q019_SearchRotatedSortedII {
    static boolean search(int[] a, int target) {
        int lo = 0, hi = a.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (a[mid] == target) return true;
            if (a[lo] == a[mid] && a[mid] == a[hi]) { lo++; hi--; continue; }
            if (a[lo] <= a[mid]) {
                if (a[lo] <= target && target < a[mid]) hi = mid - 1; else lo = mid + 1;
            } else {
                if (a[mid] < target && target <= a[hi]) lo = mid + 1; else hi = mid - 1;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        check(search(new int[]{2, 5, 6, 0, 0, 1, 2}, 0), true);
        check(search(new int[]{2, 5, 6, 0, 0, 1, 2}, 3), false);
        check(search(new int[]{1, 0, 1, 1, 1}, 0), true);
        check(search(new int[]{3, 1, 2, 3, 3, 3, 3}, 2), true);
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
