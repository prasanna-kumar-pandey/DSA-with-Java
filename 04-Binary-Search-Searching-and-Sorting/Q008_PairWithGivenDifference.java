/*
 * Problem   : find a pair with a given difference
 * Sheets    : Love Babbar 450 #99 (Searching & Sorting)
 *
 * QUESTION
 * Is there a pair of elements whose difference is n?
 *
 * APPROACH
 * Sort, then two pointers i < j: if a[j] − a[i] < n move j forward; if greater move i forward; equal (with i ≠ j) → found.
 *
 * COMPLEXITY: Time O(n log n), Space O(1)
 *
 * Run: java Q008_PairWithGivenDifference.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q008_PairWithGivenDifference {
    static boolean findPair(int[] arr, int n) {
        int[] a = arr.clone();
        Arrays.sort(a);
        int i = 0, j = 1;
        while (i < a.length && j < a.length) {
            int d = a[j] - a[i];
            if (i != j && d == n) return true;
            if (d < n) j++; else i++;
        }
        return false;
    }

    public static void main(String[] args) {
        check(findPair(new int[]{5, 20, 3, 2, 50, 80}, 78), true);
        check(findPair(new int[]{90, 70, 20, 80, 50}, 45), false);
        check(findPair(new int[]{1, 1}, 0), true);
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
