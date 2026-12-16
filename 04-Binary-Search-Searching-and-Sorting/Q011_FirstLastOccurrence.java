/*
 * Problem   : Find the first or last occurrence of a given number in a sorted array
 * Sheets    : Striver A2Z #82 (Step 4.1: Learning BS on 1D Arrays) · Love Babbar 450 #90 (Searching & Sorting)
 * Practice  : https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/
 *
 * QUESTION
 * Find the first and last index of target in a sorted array with duplicates; [-1, -1] if absent.
 *
 * APPROACH
 * Two binary searches: on a match, record the index and continue left (first) or right (last). Equivalently first = lowerBound(x) and last = upperBound(x) - 1.
 *
 * COMPLEXITY: Time O(log n), Space O(1)
 *
 * Run: java Q011_FirstLastOccurrence.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q011_FirstLastOccurrence {
    static int find(int[] a, int x, boolean first) {
        int lo = 0, hi = a.length - 1, ans = -1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (a[mid] == x) { ans = mid; if (first) hi = mid - 1; else lo = mid + 1; }
            else if (a[mid] < x) lo = mid + 1;
            else hi = mid - 1;
        }
        return ans;
    }

    static int[] searchRange(int[] a, int x) { return new int[]{find(a, x, true), find(a, x, false)}; }

    public static void main(String[] args) {
        check(searchRange(new int[]{5, 7, 7, 8, 8, 10}, 8), new int[]{3, 4});
        check(searchRange(new int[]{5, 7, 7, 8, 8, 10}, 6), new int[]{-1, -1});
        check(searchRange(new int[]{}, 0), new int[]{-1, -1});
        check(searchRange(new int[]{1, 3, 5, 5, 5, 5, 67, 123, 125}, 5), new int[]{2, 5});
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
