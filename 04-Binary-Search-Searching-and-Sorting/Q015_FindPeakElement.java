/*
 * Problem   : Find peak element
 * Sheets    : Striver A2Z #84 (Step 4.1: Learning BS on 1D Arrays)
 * Practice  : https://leetcode.com/problems/find-peak-element/
 *
 * QUESTION
 * A peak is an element strictly greater than its neighbours (outside the array counts as -∞). Neighbours are never equal. Return the index of any peak.
 *
 * APPROACH
 * If a[mid] < a[mid + 1] we are on a rising slope, so a peak exists to the right; otherwise one exists at mid or to the left. Converges in log n steps.
 *
 * COMPLEXITY: Time O(log n), Space O(1)
 *
 * Run: java Q015_FindPeakElement.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q015_FindPeakElement {
    static int findPeak(int[] a) {
        int lo = 0, hi = a.length - 1;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (a[mid] < a[mid + 1]) lo = mid + 1; else hi = mid;
        }
        return lo;
    }

    static boolean isPeak(int[] a, int i) {
        return (i == 0 || a[i] > a[i - 1]) && (i == a.length - 1 || a[i] > a[i + 1]);
    }

    public static void main(String[] args) {
        check(findPeak(new int[]{1, 2, 3, 1}), 2);
        int[] b = {1, 2, 1, 3, 5, 6, 4};
        check(isPeak(b, findPeak(b)), true);
        check(findPeak(new int[]{5}), 0);
        check(findPeak(new int[]{1, 2, 3}), 2);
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
