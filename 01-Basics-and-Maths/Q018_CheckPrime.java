/*
 * Problem   : Check for Prime
 * Sheets    : Striver A2Z #18 (Step 1.4: Know Basic Maths)
 * Practice  : https://takeuforward.org/data-structure/check-if-a-number-is-prime-or-not/
 *
 * QUESTION
 * Check whether n is a prime number (exactly two divisors: 1 and itself).
 *
 * APPROACH
 * n < 2 is not prime. Otherwise try divisors from 2 up to √n; if none divides n, it is prime. Skipping even numbers halves the work.
 *
 * COMPLEXITY: Time O(√n), Space O(1)
 *
 * Run: java Q018_CheckPrime.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q018_CheckPrime {
    static boolean isPrime(long n) {
        if (n < 2) return false;
        if (n % 2 == 0) return n == 2;
        for (long i = 3; i * i <= n; i += 2) if (n % i == 0) return false;
        return true;
    }

    public static void main(String[] args) {
        check(isPrime(1), false);
        check(isPrime(2), true);
        check(isPrime(15), false);
        check(isPrime(97), true);
        check(isPrime(1_000_000_007L), true);
        check(isPrime(1_000_000_007L * 3), false);
        int count = 0;
        for (int i = 0; i <= 100; i++) if (isPrime(i)) count++;
        check(count, 25);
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
