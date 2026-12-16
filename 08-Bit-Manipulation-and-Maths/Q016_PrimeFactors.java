/*
 * Problem   : Print Prime Factors of a Number
 * Sheets    : Striver A2Z #192 (Step 8.3: Advanced Maths)
 *
 * QUESTION
 * Return the distinct prime factors of n in increasing order.
 *
 * APPROACH
 * Trial division up to √n: whenever i divides n, record i and divide it out completely. Whatever remains above 1 is a prime factor too.
 *
 * COMPLEXITY: Time O(√n), Space O(log n)
 *
 * Run: java Q016_PrimeFactors.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q016_PrimeFactors {
    static List<Integer> primeFactors(int n) {
        List<Integer> res = new ArrayList<>();
        for (int i = 2; (long) i * i <= n; i++) {
            if (n % i == 0) {
                res.add(i);
                while (n % i == 0) n /= i;
            }
        }
        if (n > 1) res.add(n);
        return res;
    }

    public static void main(String[] args) {
        check(primeFactors(100), List.of(2, 5));
        check(primeFactors(60), List.of(2, 3, 5));
        check(primeFactors(97), List.of(97));
        check(primeFactors(1), List.of());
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
