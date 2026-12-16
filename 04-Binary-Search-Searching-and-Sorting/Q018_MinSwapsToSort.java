/*
 * Problem   : minimum no. of swaps required to sort the array
 * Sheets    : Love Babbar 450 #107 (Searching & Sorting)
 *
 * QUESTION
 * Find the minimum number of swaps to sort an array of distinct elements.
 *
 * APPROACH
 * Pair each value with its index and sort to know every element's target position. The permutation splits into cycles; a cycle of length L needs L − 1 swaps.
 *
 * COMPLEXITY: Time O(n log n), Space O(n)
 *
 * Run: java Q018_MinSwapsToSort.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q018_MinSwapsToSort {
    static int minSwaps(int[] a) {
        int n = a.length;
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, Comparator.comparingInt(i -> a[i]));
        boolean[] vis = new boolean[n];
        int swaps = 0;
        for (int i = 0; i < n; i++) {
            if (vis[i] || idx[i] == i) continue;
            int len = 0;
            for (int j = i; !vis[j]; j = idx[j]) { vis[j] = true; len++; }
            swaps += len - 1;
        }
        return swaps;
    }

    public static void main(String[] args) {
        check(minSwaps(new int[]{1, 5, 4, 3, 2}), 2);
        check(minSwaps(new int[]{2, 8, 5, 4}), 1);
        check(minSwaps(new int[]{10, 19, 6, 3, 5}), 2);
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
