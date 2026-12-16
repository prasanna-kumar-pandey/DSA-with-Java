/*
 * Problem   : Single element in a Sorted Array
 * Sheets    : Striver A2Z #89 (Step 4.1: Learning BS on 1D Arrays)
 * Practice  : https://leetcode.com/problems/single-element-in-a-sorted-array/
 *
 * QUESTION
 * In a sorted array every element appears exactly twice except one. Find it in O(log n).
 *
 * APPROACH
 * Before the single element, pairs start at even indexes (a[2k] == a[2k+1]); after it, at odd indexes. Look at mid paired with its partner (mid ^ 1): if they are equal, the single element is to the right, else to the left.
 *
 * COMPLEXITY: Time O(log n), Space O(1)
 *
 * Run: java Q025_SingleElementSorted.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q025_SingleElementSorted {
    static int singleNonDuplicate(int[] a) {
        int lo = 0, hi = a.length - 1;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (a[mid] == a[mid ^ 1]) lo = mid + 1; else hi = mid;
        }
        return a[lo];
    }

    public static void main(String[] args) {
        check(singleNonDuplicate(new int[]{1, 1, 2, 3, 3, 4, 4, 8, 8}), 2);
        check(singleNonDuplicate(new int[]{3, 3, 7, 7, 10, 11, 11}), 10);
        check(singleNonDuplicate(new int[]{5}), 5);
        check(singleNonDuplicate(new int[]{1, 1, 2}), 2);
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
