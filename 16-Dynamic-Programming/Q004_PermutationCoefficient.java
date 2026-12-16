/*
 * Problem   : Permutation CoefficientProblem
 * Sheets    : Love Babbar 450 #382 (Dynamic Programming)
 *
 * QUESTION
 * Compute P(n, k) = n! / (n − k)!, the number of ordered arrangements of k items out of n (mod 1e9+7).
 *
 * APPROACH
 * Multiply n · (n−1) · … · (n−k+1). (DP form: P(n, k) = P(n−1, k) + k·P(n−1, k−1).) Both are shown and compared.
 *
 * COMPLEXITY: Time O(k) direct, O(n·k) DP; Space O(1) / O(k)
 *
 * Run: java Q004_PermutationCoefficient.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q004_PermutationCoefficient {
    static final long MOD = 1_000_000_007L;

    static long direct(int n, int k) { long p = 1; for (int i = 0; i < k; i++) p = p * (n - i) % MOD; return p; }

    static long dp(int n, int k) {
        long[] p = new long[k + 1];
        p[0] = 1;
        for (int i = 1; i <= n; i++)
            for (int j = Math.min(i, k); j > 0; j--) p[j] = (p[j] + j * p[j - 1]) % MOD;
        return p[k];
    }

    public static void main(String[] args) {
        check(direct(10, 2), 90L);
        check(direct(10, 3), 720L);
        check(dp(10, 3), 720L);
        check(dp(500, 120), direct(500, 120));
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
