/*
 * Problem   : Product array Puzzle
 * Sheets    : Love Babbar 450 #105 (Searching & Sorting)
 *
 * QUESTION
 * Return an array where each element is the product of all other elements, without using division.
 *
 * APPROACH
 * res[i] = (product of everything to the left) × (product of everything to the right): one left-to-right pass and one right-to-left pass.
 *
 * COMPLEXITY: Time O(n), Space O(1) besides the output
 *
 * Run: java Q014_ProductArrayPuzzle.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q014_ProductArrayPuzzle {
    static long[] productExceptSelf(int[] a) {
        int n = a.length;
        long[] res = new long[n];
        long left = 1;
        for (int i = 0; i < n; i++) { res[i] = left; left *= a[i]; }
        long right = 1;
        for (int i = n - 1; i >= 0; i--) { res[i] *= right; right *= a[i]; }
        return res;
    }

    public static void main(String[] args) {
        check(productExceptSelf(new int[]{10, 3, 5, 6, 2}), new long[]{180, 600, 360, 300, 900});
        check(productExceptSelf(new int[]{12, 0}), new long[]{0, 12});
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
