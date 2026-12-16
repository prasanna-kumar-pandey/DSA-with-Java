/*
 * Problem   : GCD Or HCF
 * Sheets    : Striver A2Z #15 (Step 1.4: Know Basic Maths)
 * Practice  : https://takeuforward.org/data-structure/find-gcd-of-two-numbers/
 *
 * QUESTION
 * Find the greatest common divisor (HCF) of two numbers, and from it their LCM.
 *
 * APPROACH
 * Euclid's algorithm: gcd(a, b) = gcd(b, a % b) and gcd(a, 0) = a. Each step at least halves the larger number every two steps. LCM = a / gcd × b (divide first to avoid overflow).
 *
 * COMPLEXITY: Time O(log min(a, b)), Space O(1)
 *
 * Run: java Q015_GcdHcf.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q015_GcdHcf {
    static long gcd(long a, long b) {
        while (b != 0) {
            long t = a % b;
            a = b;
            b = t;
        }
        return a;
    }

    static long gcdBrute(long a, long b) {
        for (long d = Math.min(a, b); d >= 1; d--) if (a % d == 0 && b % d == 0) return d;
        return Math.max(a, b);
    }

    static long lcm(long a, long b) { return a / gcd(a, b) * b; }

    public static void main(String[] args) {
        check(gcd(9, 12), 3L);
        check(gcd(20, 15), 5L);
        check(gcd(17, 5), 1L);
        check(gcd(0, 7), 7L);
        check(lcm(4, 6), 12L);
        check(lcm(1_000_000_007L, 998_244_353L), 998_244_359_987_710_471L);
        Random r = new Random(1);
        for (int i = 0; i < 200; i++) {
            long a = r.nextInt(1000) + 1, b = r.nextInt(1000) + 1;
            if (gcd(a, b) != gcdBrute(a, b)) throw new AssertionError(a + " " + b);
        }
        System.out.println("  200 random pairs match the brute force   [OK]");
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
