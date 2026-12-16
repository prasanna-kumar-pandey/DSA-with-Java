/*
 * Problem   : Merge Sort
 * Sheets    : Striver A2Z #34 (Step 2.2: Sorting-II)
 * Practice  : https://takeuforward.org/data-structure/merge-sort-algorithm/
 *
 * QUESTION
 * Sort an array with merge sort.
 *
 * APPROACH
 * Divide the array into two halves, sort each half recursively, then merge the two sorted halves with two pointers into a temporary array. The recursion has log n levels and each level does O(n) merging work.
 *
 * COMPLEXITY: Time O(n log n) always, Space O(n); stable
 *
 * Run: java Q004_MergeSort.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q004_MergeSort {
    static void mergeSort(int[] a, int lo, int hi, int[] tmp) {
        if (lo >= hi) return;
        int mid = (lo + hi) / 2;
        mergeSort(a, lo, mid, tmp);
        mergeSort(a, mid + 1, hi, tmp);
        int i = lo, j = mid + 1, k = lo;
        while (i <= mid && j <= hi) tmp[k++] = a[i] <= a[j] ? a[i++] : a[j++];   // <= keeps it stable
        while (i <= mid) tmp[k++] = a[i++];
        while (j <= hi) tmp[k++] = a[j++];
        for (k = lo; k <= hi; k++) a[k] = tmp[k];
    }

    static void sort(int[] a) { mergeSort(a, 0, a.length - 1, new int[a.length]); }

    public static void main(String[] args) {
        int[] a = {3, 1, 2, 4, 1, 5, 2, 6, 4};
        sort(a);
        check(a, new int[]{1, 1, 2, 2, 3, 4, 4, 5, 6});
        Random r = new Random(11);
        for (int t = 0; t < 200; t++) {
            int[] x = r.ints(r.nextInt(100), -1000, 1000).toArray(), y = x.clone();
            sort(x);
            Arrays.sort(y);
            if (!Arrays.equals(x, y)) throw new AssertionError();
        }
        int[] big = r.ints(1_000_000).toArray(), copy = big.clone();
        sort(big);
        Arrays.sort(copy);
        check(Arrays.equals(big, copy), true);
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
