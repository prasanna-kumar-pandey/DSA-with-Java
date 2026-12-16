/*
 * Problem   : Smallest number with atleastn trailing zeroes infactorial
 * Sheets    : Love Babbar 450 #118 (Searching & Sorting)
 *
 * QUESTION
 * Find the smallest number whose factorial has at least n trailing zeros.
 *
 * APPROACH
 * Trailing zeros of x! = x/5 + x/25 + x/125 + … which grows with x → binary search the smallest x in [0, 5n] with zeros(x) ≥ n.
 *
 * COMPLEXITY: Time O(log² n), Space O(1)
 *
 * Run: java Q032_SmallestFactorialTrailingZeros.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q032_SmallestFactorialTrailingZeros {
    static long zeros(long x) { long c = 0; for (long p = 5; p <= x; p *= 5) c += x / p; return c; }

    static long findNum(long n) {
        long lo = 0, hi = 5 * n;
        while (lo < hi) { long mid = (lo + hi) / 2; if (zeros(mid) >= n) hi = mid; else lo = mid + 1; }
        return lo;
    }

    public static void main(String[] args) {
        check(findNum(1), 5L);
        check(findNum(6), 25L);
        check(findNum(5), 25L);           // 20! has 4 zeros, 25! has 6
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
