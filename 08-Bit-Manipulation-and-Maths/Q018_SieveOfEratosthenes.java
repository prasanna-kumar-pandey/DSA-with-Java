/*
 * Problem   : Sieve of Eratosthenes
 * Sheets    : Striver A2Z #194 (Step 8.3: Advanced Maths)
 * Practice  : https://leetcode.com/problems/count-primes/
 *
 * QUESTION
 * Count (and list) all primes less than n.
 *
 * APPROACH
 * Mark all numbers prime, then for each prime p starting at 2 mark its multiples from p·p as composite. Each composite is crossed out by its prime factors only.
 *
 * COMPLEXITY: Time O(n log log n), Space O(n)
 *
 * Run: java Q018_SieveOfEratosthenes.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q018_SieveOfEratosthenes {
    static boolean[] sieve(int n) {
        boolean[] composite = new boolean[Math.max(n, 2)];
        for (int p = 2; (long) p * p < n; p++)
            if (!composite[p]) for (int m = p * p; m < n; m += p) composite[m] = true;
        return composite;
    }

    static int countPrimes(int n) {
        if (n < 3) return 0;
        boolean[] c = sieve(n);
        int cnt = 0;
        for (int i = 2; i < n; i++) if (!c[i]) cnt++;
        return cnt;
    }

    public static void main(String[] args) {
        check(countPrimes(10), 4);
        check(countPrimes(0), 0);
        check(countPrimes(1_000_000), 78498);
        boolean[] c = sieve(30);
        List<Integer> primes = new ArrayList<>();
        for (int i = 2; i < 30; i++) if (!c[i]) primes.add(i);
        check(primes, List.of(2, 3, 5, 7, 11, 13, 17, 19, 23, 29));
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
