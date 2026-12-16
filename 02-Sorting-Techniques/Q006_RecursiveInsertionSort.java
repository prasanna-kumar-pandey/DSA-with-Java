/*
 * Problem   : Recursive Insertion Sort
 * Sheets    : Striver A2Z #36 (Step 2.2: Sorting-II)
 * Practice  : https://takeuforward.org/arrays/recursive-insertion-sort-algorithm/
 *
 * QUESTION
 * Implement insertion sort recursively.
 *
 * APPROACH
 * insert(a, i): place a[i] into the already sorted prefix a[0..i-1] by shifting, then call insert(a, i + 1). Base case: i == n.
 *
 * COMPLEXITY: Time O(n²), Space O(n) stack
 *
 * Run: java Q006_RecursiveInsertionSort.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q006_RecursiveInsertionSort {
    static void insertion(int[] a, int i) {
        if (i >= a.length) return;
        int key = a[i], j = i - 1;
        while (j >= 0 && a[j] > key) { a[j + 1] = a[j]; j--; }
        a[j + 1] = key;
        insertion(a, i + 1);
    }

    public static void main(String[] args) {
        int[] a = {14, 9, 15, 12, 6, 8, 13};
        insertion(a, 1);
        check(a, new int[]{6, 8, 9, 12, 13, 14, 15});
        Random r = new Random(4);
        for (int t = 0; t < 100; t++) {
            int[] x = r.ints(r.nextInt(40), -50, 50).toArray(), y = x.clone();
            insertion(x, 1);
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
