/*
 * Problem   : Binary Search to find X in sorted array
 * Sheets    : Striver A2Z #77 (Step 4.1: Learning BS on 1D Arrays)
 * Practice  : https://leetcode.com/problems/binary-search/
 *
 * QUESTION
 * Find the index of target in a sorted array of distinct integers, or -1.
 *
 * APPROACH
 * Compare with the middle element; discard the half that cannot contain the target. Iterative and recursive versions.
 *
 * COMPLEXITY: Time O(log n), Space O(1) iterative / O(log n) recursive
 *
 * Run: java Q001_BinarySearch.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q001_BinarySearch {
    static int search(int[] a, int target) {
        int lo = 0, hi = a.length - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (a[mid] == target) return mid;
            if (a[mid] < target) lo = mid + 1; else hi = mid - 1;
        }
        return -1;
    }

    static int searchRec(int[] a, int lo, int hi, int target) {
        if (lo > hi) return -1;
        int mid = lo + (hi - lo) / 2;
        if (a[mid] == target) return mid;
        return a[mid] < target ? searchRec(a, mid + 1, hi, target) : searchRec(a, lo, mid - 1, target);
    }

    public static void main(String[] args) {
        int[] a = {-1, 0, 3, 5, 9, 12};
        check(search(a, 9), 4);
        check(search(a, 2), -1);
        check(searchRec(a, 0, a.length - 1, -1), 0);
        check(searchRec(a, 0, a.length - 1, 12), 5);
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
