/*
 * Problem   : Divide two integers without using multiplication, division and mod operator
 * Sheets    : Striver A2Z #186 (Step 8.1: Learn Bit Manipulation) · Love Babbar 450 #446 (Bit Manipulation)
 * Practice  : https://leetcode.com/problems/divide-two-integers/
 *
 * QUESTION
 * Divide two 32-bit integers without using *, / or %, truncating towards zero; clamp the overflow case (-2³¹ / -1) to 2³¹ - 1.
 *
 * APPROACH
 * Work with positive longs. Repeatedly subtract the largest divisor·2^k (found by shifting) that fits into the dividend, adding 2^k to the quotient. Apply the sign at the end.
 *
 * COMPLEXITY: Time O(log² n) (O(32²)), Space O(1)
 *
 * Run: java Q010_DivideTwoIntegers.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q010_DivideTwoIntegers {
    static int divide(int dividend, int divisor) {
        if (dividend == Integer.MIN_VALUE && divisor == -1) return Integer.MAX_VALUE;
        boolean negative = (dividend < 0) != (divisor < 0);
        long a = Math.abs((long) dividend), b = Math.abs((long) divisor), q = 0;
        while (a >= b) {
            int shift = 0;
            while (a >= (b << (shift + 1))) shift++;
            a -= b << shift;
            q += 1L << shift;
        }
        return (int) (negative ? -q : q);
    }

    public static void main(String[] args) {
        check(divide(10, 3), 3);
        check(divide(7, -3), -2);
        check(divide(Integer.MIN_VALUE, -1), Integer.MAX_VALUE);
        check(divide(Integer.MIN_VALUE, 1), Integer.MIN_VALUE);
        check(divide(0, 5), 0);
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
