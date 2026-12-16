/*
 * Problem   : Find Prime Factorisation of a Number using Sieve
 * Sheets    : Striver A2Z #195 (Step 8.3: Advanced Maths)
 *
 * QUESTION
 * Answer many queries "give the prime factorisation of x" (x ≤ 10⁵ or 10⁶) quickly.
 *
 * APPROACH
 * Pre-compute the smallest prime factor spf[x] with a sieve. Then factorise x by repeatedly dividing by spf[x] — O(log x) per query.
 *
 * COMPLEXITY: Pre-computation O(N log log N), each query O(log x)
 *
 * Run: java Q019_PrimeFactorisationSieve.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q019_PrimeFactorisationSieve {
    static int[] smallestPrimeFactor(int n) {
        int[] spf = new int[n + 1];
        for (int i = 2; i <= n; i++) spf[i] = i;
        for (int p = 2; (long) p * p <= n; p++)
            if (spf[p] == p) for (int m = p * p; m <= n; m += p) if (spf[m] == m) spf[m] = p;
        return spf;
    }

    static List<Integer> factorise(int x, int[] spf) {
        List<Integer> res = new ArrayList<>();
        while (x > 1) { res.add(spf[x]); x /= spf[x]; }
        return res;
    }

    public static void main(String[] args) {
        int[] spf = smallestPrimeFactor(100_000);
        check(factorise(12, spf), List.of(2, 2, 3));
        check(factorise(97, spf), List.of(97));
        check(factorise(99_991, spf), List.of(99_991));
        check(factorise(65_536, spf).size(), 16);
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
