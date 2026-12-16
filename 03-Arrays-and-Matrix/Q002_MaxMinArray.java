/*
 * Problem   : Find the maximum and minimum element in an array
 * Sheets    : Love Babbar 450 #2 (Array) · Love Babbar 450 #94 (Searching & Sorting)
 *
 * QUESTION
 * Find the maximum and minimum of an array using as few comparisons as possible.
 *
 * APPROACH
 * Process the elements in pairs: compare the two elements with each other first (1 comparison), then the larger with the max and the smaller with the min (2 comparisons). That is about 3n/2 comparisons instead of 2n. The code counts its comparisons to show it.
 *
 * COMPLEXITY: Time O(n) with ≈ 1.5·n comparisons, Space O(1)
 *
 * Run: java Q002_MaxMinArray.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q002_MaxMinArray {
    static int comparisons;

    static int[] maxMin(int[] a) {
        comparisons = 0;
        int n = a.length, i, max, min;
        if (n % 2 == 0) {
            comparisons++;
            if (a[0] > a[1]) { max = a[0]; min = a[1]; } else { max = a[1]; min = a[0]; }
            i = 2;
        } else { max = min = a[0]; i = 1; }
        for (; i + 1 < n; i += 2) {
            int big = a[i], small = a[i + 1];
            comparisons++;
            if (small > big) { big = a[i + 1]; small = a[i]; }
            comparisons += 2;
            if (big > max) max = big;
            if (small < min) min = small;
        }
        return new int[]{max, min};
    }

    public static void main(String[] args) {
        check(maxMin(new int[]{3, 5, 4, 1, 9}), new int[]{9, 1});
        check(maxMin(new int[]{22, 14, 8, 17, 35, 3}), new int[]{35, 3});
        check(maxMin(new int[]{7}), new int[]{7, 7});
        int[] big = new Random(1).ints(1000, -5000, 5000).toArray();
        check(maxMin(big), new int[]{Arrays.stream(big).max().getAsInt(), Arrays.stream(big).min().getAsInt()});
        check(comparisons <= 1500, true);
        System.out.println("  1000 elements needed " + comparisons + " comparisons (naive: 1998)");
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
