/*
 * Problem   : Bubble Sort
 * Sheets    : Striver A2Z #32 (Step 2.1: Sorting-I)
 * Practice  : https://takeuforward.org/data-structure/bubble-sort-algorithm/
 *
 * QUESTION
 * Sort an array with bubble sort, stopping early if the array becomes sorted.
 *
 * APPROACH
 * Repeatedly swap adjacent out-of-order pairs; after pass i the largest i + 1 elements have "bubbled" to the end. If a pass makes no swap, the array is sorted — this makes the best case O(n).
 *
 * COMPLEXITY: Time O(n²) worst, O(n) best; Space O(1)
 *
 * Run: java Q002_BubbleSort.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q002_BubbleSort {
    static int passes;
    static void bubbleSort(int[] a) {
        passes = 0;
        for (int end = a.length - 1; end > 0; end--) {
            boolean swapped = false;
            passes++;
            for (int j = 0; j < end; j++) {
                if (a[j] > a[j + 1]) {
                    int t = a[j]; a[j] = a[j + 1]; a[j + 1] = t;
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    public static void main(String[] args) {
        int[] a = {13, 46, 24, 52, 20, 9};
        bubbleSort(a);
        check(a, new int[]{9, 13, 20, 24, 46, 52});
        int[] sorted = {1, 2, 3, 4, 5};
        bubbleSort(sorted);
        check(passes, 1);                        // early exit: one pass on sorted input
        Random r = new Random(3);
        for (int t = 0; t < 100; t++) {
            int[] x = r.ints(r.nextInt(30), -50, 50).toArray(), y = x.clone();
            bubbleSort(x);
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
