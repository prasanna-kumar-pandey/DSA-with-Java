/*
 * Problem   : Partitioning and Sorting Arrays with Many Repeated Entries
 * Sheets    : Love Babbar 450 #125 (Searching & Sorting)
 *
 * QUESTION
 * Sort arrays with many repeated values efficiently (quicksort with 3-way partitioning).
 *
 * APPROACH
 * Partition into < pivot, == pivot, > pivot (Dutch national flag) and recurse only on the outer parts. All copies of the pivot are placed in one step, so arrays with few distinct values sort in near-linear time.
 *
 * COMPLEXITY: Time O(n log k) for k distinct values (average), Space O(log n)
 *
 * Run: java Q040_ThreeWayQuickSort.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q040_ThreeWayQuickSort {
    static void sort(int[] a, int lo, int hi) {
        if (lo >= hi) return;
        int pivot = a[lo + (hi - lo) / 2], lt = lo, i = lo, gt = hi;
        while (i <= gt) {
            if (a[i] < pivot) { int t = a[i]; a[i++] = a[lt]; a[lt++] = t; }
            else if (a[i] > pivot) { int t = a[i]; a[i] = a[gt]; a[gt--] = t; }
            else i++;
        }
        sort(a, lo, lt - 1);
        sort(a, gt + 1, hi);
    }

    public static void main(String[] args) {
        int[] a = {4, 9, 4, 4, 1, 9, 4, 4, 9, 4, 4, 1, 4};
        sort(a, 0, a.length - 1);
        check(a, new int[]{1, 1, 4, 4, 4, 4, 4, 4, 4, 4, 9, 9, 9});
        int[] big = new Random(13).ints(200000, 0, 5).toArray(), copy = big.clone();
        sort(big, 0, big.length - 1);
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
