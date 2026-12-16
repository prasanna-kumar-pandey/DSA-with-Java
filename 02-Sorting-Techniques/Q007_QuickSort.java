/*
 * Problem   : Quick Sort
 * Sheets    : Striver A2Z #37 (Step 2.2: Sorting-II)
 * Practice  : https://takeuforward.org/data-structure/quick-sort-algorithm/
 *
 * QUESTION
 * Sort an array with quick sort.
 *
 * APPROACH
 * Pick a pivot, partition so that smaller elements go left and larger go right (the pivot lands in its final place), then sort both sides recursively. A random pivot avoids the O(n²) worst case on already sorted input. This uses Hoare-style partitioning around a random pivot value.
 *
 * COMPLEXITY: Time O(n log n) average, O(n²) worst; Space O(log n) stack
 *
 * Run: java Q007_QuickSort.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q007_QuickSort {
    static final Random RND = new Random(99);

    static void quickSort(int[] a, int lo, int hi) {
        if (lo >= hi) return;
        int pivot = a[lo + RND.nextInt(hi - lo + 1)];
        int i = lo, j = hi;
        while (i <= j) {
            while (a[i] < pivot) i++;
            while (a[j] > pivot) j--;
            if (i <= j) {
                int t = a[i]; a[i] = a[j]; a[j] = t;
                i++;
                j--;
            }
        }
        quickSort(a, lo, j);
        quickSort(a, i, hi);
    }

    // Striver's version: pivot = first element, put it in its correct place (Lomuto-like)
    static int partitionFirst(int[] a, int lo, int hi) {
        int pivot = a[lo], i = lo, j = hi;
        while (i < j) {
            while (i <= hi - 1 && a[i] <= pivot) i++;
            while (j >= lo + 1 && a[j] > pivot) j--;
            if (i < j) { int t = a[i]; a[i] = a[j]; a[j] = t; }
        }
        int t = a[lo]; a[lo] = a[j]; a[j] = t;
        return j;
    }

    static void quickSortFirstPivot(int[] a, int lo, int hi) {
        if (lo >= hi) return;
        int p = partitionFirst(a, lo, hi);
        quickSortFirstPivot(a, lo, p - 1);
        quickSortFirstPivot(a, p + 1, hi);
    }

    public static void main(String[] args) {
        int[] a = {4, 6, 2, 5, 7, 9, 1, 3};
        quickSort(a, 0, a.length - 1);
        check(a, new int[]{1, 2, 3, 4, 5, 6, 7, 9});
        int[] b = {4, 6, 2, 5, 7, 9, 1, 3};
        quickSortFirstPivot(b, 0, b.length - 1);
        check(b, new int[]{1, 2, 3, 4, 5, 6, 7, 9});
        Random r = new Random(8);
        for (int t = 0; t < 200; t++) {
            int[] x = r.ints(r.nextInt(100), -20, 20).toArray(), y = x.clone(), z = x.clone();
            quickSort(x, 0, x.length - 1);
            quickSortFirstPivot(z, 0, z.length - 1);
            Arrays.sort(y);
            if (!Arrays.equals(x, y) || !Arrays.equals(z, y)) throw new AssertionError();
        }
        int[] sortedBig = IntStream.range(0, 1_000_000).toArray();
        quickSort(sortedBig, 0, sortedBig.length - 1);           // random pivot: fast even on sorted input
        check(sortedBig[999_999], 999_999);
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
