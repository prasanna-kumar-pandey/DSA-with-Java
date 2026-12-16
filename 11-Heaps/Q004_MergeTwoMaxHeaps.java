/*
 * Problem   : Merge 2 Binary Max Heaps
 * Sheets    : Love Babbar 450 #317 (Heap)
 *
 * QUESTION
 * Merge two max-heaps (given as arrays) into one max-heap.
 *
 * APPROACH
 * Concatenate the arrays and build a heap bottom-up: heapify every internal node from the last one to the root (O(n) total).
 *
 * COMPLEXITY: Time O(n + m), Space O(n + m)
 *
 * Run: java Q004_MergeTwoMaxHeaps.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q004_MergeTwoMaxHeaps {
    static void heapify(int[] a, int n, int i) {
        while (true) {
            int big = i, l = 2 * i + 1, r = 2 * i + 2;
            if (l < n && a[l] > a[big]) big = l;
            if (r < n && a[r] > a[big]) big = r;
            if (big == i) return;
            int t = a[i]; a[i] = a[big]; a[big] = t;
            i = big;
        }
    }

    static int[] mergeHeaps(int[] a, int[] b) {
        int[] m = new int[a.length + b.length];
        System.arraycopy(a, 0, m, 0, a.length);
        System.arraycopy(b, 0, m, a.length, b.length);
        for (int i = m.length / 2 - 1; i >= 0; i--) heapify(m, m.length, i);
        return m;
    }

    static boolean isMaxHeap(int[] a) { for (int i = 1; i < a.length; i++) if (a[(i - 1) / 2] < a[i]) return false; return true; }

    public static void main(String[] args) {
        int[] m = mergeHeaps(new int[]{10, 5, 6, 2}, new int[]{12, 7, 9});
        check(m, new int[]{12, 10, 9, 2, 5, 7, 6});
        check(isMaxHeap(m), true);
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
