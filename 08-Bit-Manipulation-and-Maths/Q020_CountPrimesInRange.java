/*
 * Problem   : Count primes in range L to R
 * Sheets    : Striver A2Z #456 (Step 8.3: Advanced Maths)
 *
 * QUESTION
 * Answer many queries "how many primes lie in [L, R]?" for R up to about 10^6.
 *
 * APPROACH
 * Build a Sieve of Eratosthenes once up to the maximum R, then a prefix count cnt[x] = number of primes ≤ x. Each query is cnt[R] − cnt[L − 1] in O(1).
 *
 * COMPLEXITY: Preprocessing O(N log log N), O(1) per query, Space O(N)
 *
 * Run: java Q020_CountPrimesInRange.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q020_CountPrimesInRange {
    static int[] primeCount(int n) {
        boolean[] composite = new boolean[n + 1];
        int[] cnt = new int[n + 1];
        for (int i = 2; (long) i * i <= n; i++)
            if (!composite[i]) for (int j = i * i; j <= n; j += i) composite[j] = true;
        for (int x = 2; x <= n; x++) cnt[x] = cnt[x - 1] + (composite[x] ? 0 : 1);
        return cnt;
    }

    static int[] countPrimes(int[][] queries) {
        int max = 2;
        for (int[] q : queries) max = Math.max(max, q[1]);
        int[] cnt = primeCount(max);
        int[] res = new int[queries.length];
        for (int i = 0; i < queries.length; i++) res[i] = cnt[queries[i][1]] - (queries[i][0] > 0 ? cnt[queries[i][0] - 1] : 0);
        return res;
    }

    public static void main(String[] args) {
        check(countPrimes(new int[][]{{1, 10}, {5, 10}, {11, 19}, {14, 16}}), new int[]{4, 2, 4, 0});
        check(countPrimes(new int[][]{{1, 1000000}}), new int[]{78498});
        check(countPrimes(new int[][]{{2, 2}, {0, 1}}), new int[]{1, 0});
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
