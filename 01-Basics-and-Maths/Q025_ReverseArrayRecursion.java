/*
 * Problem   : Reverse an array
 * Sheets    : Striver A2Z #25 (Step 1.5: Learn Basic Recursion) · Love Babbar 450 #1 (Array)
 * Practice  : https://takeuforward.org/data-structure/reverse-a-given-array/
 *
 * QUESTION
 * Reverse an array in place using recursion.
 *
 * APPROACH
 * Two-pointer recursion: swap a[l] and a[r], then recurse on (l + 1, r - 1) until l ≥ r. A single-pointer version swaps a[i] with a[n - 1 - i] until i ≥ n / 2.
 *
 * COMPLEXITY: Time O(n), Space O(n) stack
 *
 * Run: java Q025_ReverseArrayRecursion.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q025_ReverseArrayRecursion {
    static void reverse(int[] a, int l, int r) {
        if (l >= r) return;
        int t = a[l]; a[l] = a[r]; a[r] = t;
        reverse(a, l + 1, r - 1);
    }

    static void reverseOnePointer(int[] a, int i) {
        int n = a.length;
        if (i >= n / 2) return;
        int t = a[i]; a[i] = a[n - 1 - i]; a[n - 1 - i] = t;
        reverseOnePointer(a, i + 1);
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        reverse(a, 0, a.length - 1);
        check(a, new int[]{5, 4, 3, 2, 1});
        int[] b = {1, 2, 3, 4};
        reverseOnePointer(b, 0);
        check(b, new int[]{4, 3, 2, 1});
        int[] c = {};
        reverse(c, 0, -1);
        check(c, new int[]{});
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
