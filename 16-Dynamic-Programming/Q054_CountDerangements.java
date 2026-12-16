/*
 * Problem   : Count Derangements (Permutation such that no element appears in its original position) [ IMPORTANT ]
 * Sheets    : Love Babbar 450 #425 (Dynamic Programming)
 *
 * QUESTION
 * Count the permutations of n elements in which no element stays in its original position (mod 1e9+7).
 *
 * APPROACH
 * D(n) = (n − 1)·(D(n − 1) + D(n − 2)): element 1 goes to position i (n − 1 choices); either i goes to position 1 (D(n−2)) or not (D(n−1)).
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q054_CountDerangements.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q054_CountDerangements {
    static long countDer(int n) {
        long mod = 1_000_000_007L, a = 1, b = 0;          // D(0), D(1)
        if (n == 0) return 1;
        for (int i = 2; i <= n; i++) { long c = (long) (i - 1) * ((a + b) % mod) % mod; a = b; b = c; }
        return b;
    }

    public static void main(String[] args) {
        check(countDer(2), 1L);
        check(countDer(3), 2L);
        check(countDer(4), 9L);
        check(countDer(5), 44L);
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
