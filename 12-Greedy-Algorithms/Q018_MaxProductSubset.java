/*
 * Problem   : Maximum product subset of an array
 * Sheets    : Love Babbar 450 #233 (Greedy)
 *
 * QUESTION
 * Find the maximum product of a non-empty subset of the array.
 *
 * APPROACH
 * Multiply all non-zero numbers; if the count of negatives is odd, drop the negative closest to zero. Edge cases: all zeros → 0; a single negative and the rest zeros → 0; a single negative alone → itself.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q018_MaxProductSubset.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q018_MaxProductSubset {
    static long maxProduct(int[] a) {
        if (a.length == 1) return a[0];
        int neg = 0, zero = 0, maxNeg = Integer.MIN_VALUE;
        long prod = 1;
        for (int x : a) {
            if (x == 0) { zero++; continue; }
            if (x < 0) { neg++; maxNeg = Math.max(maxNeg, x); }
            prod *= x;
        }
        if (zero == a.length) return 0;
        if (neg % 2 == 1) {
            if (neg == 1 && zero + neg == a.length) return 0;
            prod /= maxNeg;
        }
        return prod;
    }

    static long brute(int[] a) {
        long best = Long.MIN_VALUE;
        for (int m = 1; m < (1 << a.length); m++) { long p = 1; for (int i = 0; i < a.length; i++) if ((m >> i & 1) == 1) p *= a[i]; best = Math.max(best, p); }
        return best;
    }

    public static void main(String[] args) {
        check(maxProduct(new int[]{-1, -1, -2, 4, 3}), 24L);
        check(maxProduct(new int[]{-1, 0}), 0L);
        check(maxProduct(new int[]{0, 0, 0}), 0L);
        check(maxProduct(new int[]{-5}), -5L);
        Random r = new Random(16);
        for (int t = 0; t < 500; t++) {
            int[] a = r.ints(1 + r.nextInt(8), -4, 5).toArray();
            if (maxProduct(a) != brute(a)) throw new AssertionError(Arrays.toString(a));
        }
        System.out.println("  500 random arrays match the 2^n brute force   [OK]");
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
