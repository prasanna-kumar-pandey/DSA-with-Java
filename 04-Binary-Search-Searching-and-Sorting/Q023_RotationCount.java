/*
 * Problem   : Find out how many times has an array been rotated
 * Sheets    : Striver A2Z #88 (Step 4.1: Learning BS on 1D Arrays) · Love Babbar 450 #111 (Searching & Sorting)
 *
 * QUESTION
 * How many times was a sorted array (distinct values) rotated to the right? It equals the index of the minimum element, which is also called the pivot.
 *
 * APPROACH
 * Binary-search the index of the minimum as in the previous problem.
 *
 * COMPLEXITY: Time O(log n), Space O(1)
 *
 * Run: java Q023_RotationCount.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q023_RotationCount {
    static int rotations(int[] a) {
        int lo = 0, hi = a.length - 1;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            if (a[mid] > a[hi]) lo = mid + 1; else hi = mid;
        }
        return lo;
    }

    public static void main(String[] args) {
        check(rotations(new int[]{4, 5, 6, 7, 0, 1, 2, 3}), 4);
        check(rotations(new int[]{3, 4, 5, 1, 2}), 3);
        check(rotations(new int[]{1, 2, 3}), 0);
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
