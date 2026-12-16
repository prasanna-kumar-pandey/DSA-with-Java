/*
 * Problem   : Pow(x, n)
 * Sheets    : Striver A2Z #155 (Step 7.1: Get a Strong Hold) · Striver A2Z #196 (Step 8.3: Advanced Maths)
 * Practice  : https://leetcode.com/problems/powx-n/
 *
 * QUESTION
 * Compute x raised to the power n (n can be negative or as small as Integer.MIN_VALUE).
 *
 * APPROACH
 * Fast (binary) exponentiation: xⁿ = (x²)^(n/2) for even n, and x·xⁿ⁻¹ for odd n. For negative n compute (1/x)^|n| — store n in a long because -Integer.MIN_VALUE overflows int.
 *
 * COMPLEXITY: Time O(log n), Space O(log n) recursive / O(1) iterative
 *
 * Run: java Q003_PowXN.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q003_PowXN {
    static double powRec(double x, long n) {
        if (n == 0) return 1;
        if (n < 0) return powRec(1 / x, -n);
        double half = powRec(x, n / 2);
        return n % 2 == 0 ? half * half : half * half * x;
    }

    static double powIter(double x, int n) {
        long e = n;
        if (e < 0) { x = 1 / x; e = -e; }
        double res = 1;
        while (e > 0) {
            if ((e & 1) == 1) res *= x;
            x *= x;
            e >>= 1;
        }
        return res;
    }

    public static void main(String[] args) {
        checkNear(powRec(2.0, 10), 1024.0);
        checkNear(powIter(2.1, 3), 9.261);
        checkNear(powIter(2.0, -2), 0.25);
        checkNear(powIter(1.0, Integer.MIN_VALUE), 1.0);
        checkNear(powRec(2.0, -2147483648L), 0.0);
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
