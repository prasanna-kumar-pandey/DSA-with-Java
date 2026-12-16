/*
 * Problem   : Left rotate an array by D places
 * Sheets    : Striver A2Z #43 (Step 3.1: Easy)
 * Practice  : https://leetcode.com/problems/rotate-array/
 *
 * QUESTION
 * Rotate an array left by d places (and right by k places, LeetCode 189) in place.
 *
 * APPROACH
 * Reversal algorithm: to rotate left by d, reverse a[0..d-1], reverse a[d..n-1], then reverse the whole array. Right by k = left by n - k. Take d % n first. A temporary array of d elements also works but uses O(d) space.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q011_RotateByD.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q011_RotateByD {
    static void reverse(int[] a, int l, int r) {
        while (l < r) { int t = a[l]; a[l++] = a[r]; a[r--] = t; }
    }

    static void rotateLeft(int[] a, int d) {
        int n = a.length;
        if (n == 0) return;
        d %= n;
        reverse(a, 0, d - 1);
        reverse(a, d, n - 1);
        reverse(a, 0, n - 1);
    }

    static void rotateRight(int[] a, int k) {
        if (a.length == 0) return;
        rotateLeft(a, a.length - k % a.length);
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5, 6, 7};
        rotateLeft(a, 3);
        check(a, new int[]{4, 5, 6, 7, 1, 2, 3});
        int[] b = {1, 2, 3, 4, 5, 6, 7};
        rotateRight(b, 3);
        check(b, new int[]{5, 6, 7, 1, 2, 3, 4});
        int[] c = {1, 2};
        rotateLeft(c, 5);
        check(c, new int[]{2, 1});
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
