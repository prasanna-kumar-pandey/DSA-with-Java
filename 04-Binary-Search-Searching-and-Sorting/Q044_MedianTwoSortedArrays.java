/*
 * Problem   : Median of two sorted arrays
 * Sheets    : Striver A2Z #100 (Step 4.3: Find Answers by BS in Search Space) · Striver A2Z #106 (Step 4.3: Find Answers by BS in Search Space) · Love Babbar 450 #35 (Array) · Love Babbar 450 #36 (Array)
 * Practice  : https://leetcode.com/problems/median-of-two-sorted-arrays/
 *
 * QUESTION
 * Find the median of two sorted arrays of sizes n and m (equal or different) in O(log(min(n, m))).
 *
 * APPROACH
 * Binary-search how many elements (cut) to take from the smaller array for the left half; the rest come from the other array so the left half has (n + m + 1) / 2 elements. A cut is correct when l1 ≤ r2 and l2 ≤ r1 (l = last element taken, r = first not taken). Then the median is max(l1, l2) for an odd total, or the average of max(l1, l2) and min(r1, r2).
 *
 * COMPLEXITY: Time O(log min(n, m)), Space O(1)
 *
 * Run: java Q044_MedianTwoSortedArrays.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q044_MedianTwoSortedArrays {
    static double median(int[] a, int[] b) {
        if (a.length > b.length) return median(b, a);
        int n = a.length, m = b.length, half = (n + m + 1) / 2;
        int lo = 0, hi = n;
        while (lo <= hi) {
            int c1 = (lo + hi) / 2, c2 = half - c1;
            int l1 = c1 > 0 ? a[c1 - 1] : Integer.MIN_VALUE, r1 = c1 < n ? a[c1] : Integer.MAX_VALUE;
            int l2 = c2 > 0 ? b[c2 - 1] : Integer.MIN_VALUE, r2 = c2 < m ? b[c2] : Integer.MAX_VALUE;
            if (l1 <= r2 && l2 <= r1) {
                if ((n + m) % 2 == 1) return Math.max(l1, l2);
                return ((double) Math.max(l1, l2) + Math.min(r1, r2)) / 2.0;
            }
            if (l1 > r2) hi = c1 - 1; else lo = c1 + 1;
        }
        return 0;
    }

    static double brute(int[] a, int[] b) {
        int[] all = IntStream.concat(Arrays.stream(a), Arrays.stream(b)).sorted().toArray();
        int k = all.length;
        return k % 2 == 1 ? all[k / 2] : (all[k / 2 - 1] + all[k / 2]) / 2.0;
    }

    public static void main(String[] args) {
        checkNear(median(new int[]{1, 3}, new int[]{2}), 2.0);
        checkNear(median(new int[]{1, 2}, new int[]{3, 4}), 2.5);
        checkNear(median(new int[]{1, 12, 15, 26, 38}, new int[]{2, 13, 17, 30, 45}), 16.0);   // equal sizes
        checkNear(median(new int[]{}, new int[]{7}), 7.0);
        Random r = new Random(1);
        for (int t = 0; t < 500; t++) {
            int[] a = r.ints(r.nextInt(8), -20, 20).sorted().toArray(), b = r.ints(r.nextInt(8) + 1, -20, 20).sorted().toArray();
            if (Math.abs(median(a, b) - brute(a, b)) > 1e-9) throw new AssertionError();
        }
        System.out.println("  500 random tests match the brute force   [OK]");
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
