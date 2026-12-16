/*
 * Problem   : Insertion Sort
 * Sheets    : Striver A2Z #33 (Step 2.1: Sorting-I)
 * Practice  : https://takeuforward.org/data-structure/insertion-sort-algorithm/
 *
 * QUESTION
 * Sort an array with insertion sort.
 *
 * APPROACH
 * Take each element and shift the larger elements of the sorted prefix one place right until its correct spot is found — like sorting playing cards in your hand. Very fast for nearly sorted arrays.
 *
 * COMPLEXITY: Time O(n²) worst, O(n) best; Space O(1); stable
 *
 * Run: java Q003_InsertionSort.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q003_InsertionSort {
    static void insertionSort(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int key = a[i], j = i - 1;
            while (j >= 0 && a[j] > key) {
                a[j + 1] = a[j];
                j--;
            }
            a[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        int[] a = {14, 9, 15, 12, 6, 8, 13};
        insertionSort(a);
        check(a, new int[]{6, 8, 9, 12, 13, 14, 15});
        Random r = new Random(5);
        for (int t = 0; t < 100; t++) {
            int[] x = r.ints(r.nextInt(30), -50, 50).toArray(), y = x.clone();
            insertionSort(x);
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
