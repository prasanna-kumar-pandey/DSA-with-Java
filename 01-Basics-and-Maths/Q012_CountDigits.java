/*
 * Problem   : Count Digits
 * Sheets    : Striver A2Z #12 (Step 1.4: Know Basic Maths)
 * Practice  : https://takeuforward.org/data-structure/count-digits-in-a-number/
 *
 * QUESTION
 * Given a positive integer n, return how many digits it has. (A variant also asked: count the digits that evenly divide n.)
 *
 * APPROACH
 * Repeatedly remove the last digit with n /= 10 and count the steps. Alternatively use ⌊log10(n)⌋ + 1. For the variant, check each digit d ≠ 0 with n % d == 0.
 *
 * COMPLEXITY: Time O(log₁₀ n), Space O(1)
 *
 * Run: java Q012_CountDigits.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q012_CountDigits {
    static int countDigits(long n) {
        if (n == 0) return 1;
        int c = 0;
        while (n > 0) { c++; n /= 10; }
        return c;
    }

    static int countDividingDigits(int n) {
        int c = 0;
        for (int x = n; x > 0; x /= 10) {
            int d = x % 10;
            if (d != 0 && n % d == 0) c++;
        }
        return c;
    }

    public static void main(String[] args) {
        check(countDigits(12345), 5);
        check(countDigits(7), 1);
        check(countDigits(0), 1);
        check(countDigits(9_000_000_000L), 10);
        check((int) Math.log10(12345) + 1, 5);
        check(countDividingDigits(12), 2);
        check(countDividingDigits(2446), 1);
        check(countDividingDigits(23), 0);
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
