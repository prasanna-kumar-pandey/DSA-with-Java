/*
 * Problem   : Next Permutation
 * Sheets    : Striver A2Z #59 (Step 3.2: Medium) · Love Babbar 450 #15 (Array)
 * Practice  : https://leetcode.com/problems/next-permutation/
 *
 * QUESTION
 * Rearrange the numbers into the next lexicographically greater permutation; if it is the largest, return the smallest (sorted ascending). Do it in place.
 *
 * APPROACH
 * 1) From the right, find the first index i with a[i] < a[i+1] (the "break point"). 2) If none, reverse the whole array. 3) Otherwise find the rightmost element greater than a[i], swap them, and reverse the suffix after i (it is in decreasing order, so reversing makes it the smallest).
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q038_NextPermutation.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q038_NextPermutation {
    static void nextPermutation(int[] a) {
        int n = a.length, i = n - 2;
        while (i >= 0 && a[i] >= a[i + 1]) i--;
        if (i >= 0) {
            int j = n - 1;
            while (a[j] <= a[i]) j--;
            int t = a[i]; a[i] = a[j]; a[j] = t;
        }
        for (int l = i + 1, r = n - 1; l < r; l++, r--) { int t = a[l]; a[l] = a[r]; a[r] = t; }
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3};
        nextPermutation(a);
        check(a, new int[]{1, 3, 2});
        int[] b = {3, 2, 1};
        nextPermutation(b);
        check(b, new int[]{1, 2, 3});
        int[] c = {2, 1, 5, 4, 3, 0, 0};
        nextPermutation(c);
        check(c, new int[]{2, 3, 0, 0, 1, 4, 5});
        int[] d = {1, 1, 5};
        nextPermutation(d);
        check(d, new int[]{1, 5, 1});
        int[] p = {1, 2, 3, 4};
        int count = 1;
        while (true) { nextPermutation(p); if (Arrays.equals(p, new int[]{1, 2, 3, 4})) break; count++; }
        check(count, 24);                                   // cycles through all 4! permutations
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
