/*
 * Problem   : Recursive Bubble Sort
 * Sheets    : Striver A2Z #35 (Step 2.2: Sorting-II)
 * Practice  : https://takeuforward.org/arrays/recursive-bubble-sort-algorithm/
 *
 * QUESTION
 * Implement bubble sort recursively.
 *
 * APPROACH
 * One pass of bubbling moves the largest element of a[0..n-1] to index n - 1; then recursively sort the first n - 1 elements. Base case n == 1. Stop early when a pass makes no swap.
 *
 * COMPLEXITY: Time O(n²), Space O(n) stack
 *
 * Run: java Q005_RecursiveBubbleSort.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q005_RecursiveBubbleSort {
    static void bubble(int[] a, int n) {
        if (n <= 1) return;
        boolean swapped = false;
        for (int j = 0; j < n - 1; j++) {
            if (a[j] > a[j + 1]) { int t = a[j]; a[j] = a[j + 1]; a[j + 1] = t; swapped = true; }
        }
        if (!swapped) return;
        bubble(a, n - 1);
    }

    public static void main(String[] args) {
        int[] a = {13, 46, 24, 52, 20, 9};
        bubble(a, a.length);
        check(a, new int[]{9, 13, 20, 24, 46, 52});
        Random r = new Random(2);
        for (int t = 0; t < 100; t++) {
            int[] x = r.ints(r.nextInt(40), -50, 50).toArray(), y = x.clone();
            bubble(x, x.length);
            Arrays.sort(y);
            if (!Arrays.equals(x, y)) throw new AssertionError();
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
