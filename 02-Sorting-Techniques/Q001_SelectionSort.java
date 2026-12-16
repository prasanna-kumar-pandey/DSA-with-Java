/*
 * Problem   : Selection Sort
 * Sheets    : Striver A2Z #31 (Step 2.1: Sorting-I)
 * Practice  : https://takeuforward.org/sorting/selection-sort-algorithm/
 *
 * QUESTION
 * Sort an array in increasing order with selection sort.
 *
 * APPROACH
 * For each position i, find the minimum of a[i..n-1] and swap it into position i. After pass i, the first i + 1 elements are final.
 *
 * COMPLEXITY: Time O(n²) always, Space O(1)
 *
 * Run: java Q001_SelectionSort.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q001_SelectionSort {
    static void selectionSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < a.length; j++) if (a[j] < a[min]) min = j;
            int t = a[i]; a[i] = a[min]; a[min] = t;
        }
    }

    public static void main(String[] args) {
        int[] a = {13, 46, 24, 52, 20, 9};
        selectionSort(a);
        check(a, new int[]{9, 13, 20, 24, 46, 52});
        Random r = new Random(7);
        for (int t = 0; t < 100; t++) {
            int[] x = r.ints(r.nextInt(30), -50, 50).toArray(), y = x.clone();
            selectionSort(x);
            Arrays.sort(y);
            if (!Arrays.equals(x, y)) throw new AssertionError(Arrays.toString(x));
        }
        System.out.println("  100 random arrays sorted correctly   [OK]");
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
