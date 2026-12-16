/*
 * Problem   : Convert min Heap to max Heap
 * Sheets    : Striver A2Z #244 (Step 11.1: Learning) · Love Babbar 450 #326 (Heap)
 *
 * QUESTION
 * Convert an array that is a min-heap into a max-heap.
 *
 * APPROACH
 * Ignore the existing order and build a max-heap bottom-up: sift down every parent from n/2 − 1 to 0. Building is O(n).
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q005_MinHeapToMaxHeap.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q005_MinHeapToMaxHeap {
    static void siftDown(int[] a, int i) {
        int n = a.length;
        while (true) {
            int big = i, l = 2 * i + 1, r = l + 1;
            if (l < n && a[l] > a[big]) big = l;
            if (r < n && a[r] > a[big]) big = r;
            if (big == i) return;
            int t = a[i]; a[i] = a[big]; a[big] = t;
            i = big;
        }
    }

    static void convert(int[] a) { for (int i = a.length / 2 - 1; i >= 0; i--) siftDown(a, i); }

    static boolean isMaxHeap(int[] a) { for (int i = 1; i < a.length; i++) if (a[(i - 1) / 2] < a[i]) return false; return true; }

    public static void main(String[] args) {
        int[] a = {3, 5, 9, 6, 8, 20, 10, 12, 18, 9};
        convert(a);
        check(a, new int[]{20, 18, 10, 12, 9, 9, 3, 5, 6, 8});
        check(isMaxHeap(a), true);
        int[] b = {1, 2, 3, 4};
        convert(b);
        check(isMaxHeap(b), true);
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
