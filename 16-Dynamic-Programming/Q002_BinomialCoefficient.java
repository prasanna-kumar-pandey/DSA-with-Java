/*
 * Problem   : Binomial CoefficientProblem
 * Sheets    : Love Babbar 450 #381 (Dynamic Programming)
 *
 * QUESTION
 * Compute nCr modulo 1e9+7 (0 when r > n).
 *
 * APPROACH
 * Pascal's rule C(n, r) = C(n−1, r−1) + C(n−1, r) with one row of size r + 1, updated from right to left.
 *
 * COMPLEXITY: Time O(n·r), Space O(r)
 *
 * Run: java Q002_BinomialCoefficient.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q002_BinomialCoefficient {
    static int nCr(int n, int r) {
        if (r > n) return 0;
        long mod = 1_000_000_007L;
        long[] c = new long[r + 1];
        c[0] = 1;
        for (int i = 1; i <= n; i++)
            for (int j = Math.min(i, r); j > 0; j--) c[j] = (c[j] + c[j - 1]) % mod;
        return (int) c[r];
    }

    public static void main(String[] args) {
        check(nCr(3, 2), 3);
        check(nCr(2, 4), 0);
        java.math.BigInteger b = java.math.BigInteger.ONE;
        for (int i = 0; i < 500; i++) b = b.multiply(java.math.BigInteger.valueOf(1000 - i)).divide(java.math.BigInteger.valueOf(i + 1));
        check(nCr(1000, 500), b.mod(java.math.BigInteger.valueOf(1_000_000_007L)).intValue());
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
