/*
 * Problem   : Count Good numbers
 * Sheets    : Striver A2Z #156 (Step 7.1: Get a Strong Hold)
 * Practice  : https://leetcode.com/problems/count-good-numbers/
 *
 * QUESTION
 * A digit string is good if digits at even indexes are even (0,2,4,6,8: 5 choices) and digits at odd indexes are prime (2,3,5,7: 4 choices). Count good strings of length n modulo 1e9+7 (n up to 10^15).
 *
 * APPROACH
 * There are ⌈n/2⌉ even positions and ⌊n/2⌋ odd positions, so the answer is 5^⌈n/2⌉ · 4^⌊n/2⌋ mod p, computed with modular fast exponentiation.
 *
 * COMPLEXITY: Time O(log n), Space O(1)
 *
 * Run: java Q005_CountGoodNumbers.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q005_CountGoodNumbers {
    static final long MOD = 1_000_000_007L;

    static long modPow(long b, long e) {
        long r = 1;
        b %= MOD;
        while (e > 0) {
            if ((e & 1) == 1) r = r * b % MOD;
            b = b * b % MOD;
            e >>= 1;
        }
        return r;
    }

    static int countGoodNumbers(long n) {
        return (int) (modPow(5, (n + 1) / 2) * modPow(4, n / 2) % MOD);
    }

    public static void main(String[] args) {
        check(countGoodNumbers(1), 5);
        check(countGoodNumbers(4), 400);
        check(countGoodNumbers(50), 564908303);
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
