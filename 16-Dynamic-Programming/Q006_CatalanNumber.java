/*
 * Problem   : Program for nth Catalan Number
 * Sheets    : Love Babbar 450 #383 (Dynamic Programming)
 *
 * QUESTION
 * Compute the n-th Catalan number (mod 1e9+7). It counts BSTs with n keys, balanced bracket strings of length 2n, triangulations, …
 *
 * APPROACH
 * C(0) = 1, C(n) = Σ_{i=0}^{n−1} C(i)·C(n−1−i): choose the root, i keys go left and the rest right.
 *
 * COMPLEXITY: Time O(n²), Space O(n)
 *
 * Run: java Q006_CatalanNumber.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q006_CatalanNumber {
    static long[] catalan(int n) {
        long mod = 1_000_000_007L;
        long[] c = new long[n + 1];
        c[0] = 1;
        for (int i = 1; i <= n; i++) for (int j = 0; j < i; j++) c[i] = (c[i] + c[j] * c[i - 1 - j]) % mod;
        return c;
    }

    public static void main(String[] args) {
        check(Arrays.copyOf(catalan(9), 10), new long[]{1, 1, 2, 5, 14, 42, 132, 429, 1430, 4862});
        check(catalan(19)[19], 1767263190L % 1_000_000_007L);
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
