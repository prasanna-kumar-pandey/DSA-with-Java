/*
 * Problem   : Check if an array represents a min-heap or not
 * Sheets    : Striver A2Z #243 (Step 11.1: Learning)
 *
 * QUESTION
 * Check whether an array represents a min-heap.
 *
 * APPROACH
 * Every parent index i < n/2 must satisfy a[i] ≤ a[2i+1] and a[i] ≤ a[2i+2] (when the child exists).
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q003_CheckMinHeapArray.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q003_CheckMinHeapArray {
    static boolean isMinHeap(int[] a) {
        for (int i = 0; 2 * i + 1 < a.length; i++) {
            if (a[i] > a[2 * i + 1]) return false;
            if (2 * i + 2 < a.length && a[i] > a[2 * i + 2]) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        check(isMinHeap(new int[]{10, 20, 30, 21, 23}), true);
        check(isMinHeap(new int[]{10, 20, 30, 25, 15}), false);
        check(isMinHeap(new int[]{1}), true);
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
