/*
 * Problem   : Reverse a Number
 * Sheets    : Striver A2Z #13 (Step 1.4: Know Basic Maths)
 * Practice  : https://leetcode.com/problems/reverse-integer/
 *
 * QUESTION
 * Reverse the digits of a 32-bit signed integer. If the reversed value overflows the int range, return 0.
 *
 * APPROACH
 * Build the answer digit by digit: rev = rev * 10 + n % 10. Before multiplying, check that rev will not exceed Integer.MAX_VALUE / 10 (or go below MIN_VALUE / 10). Java's % keeps the sign, so negatives work automatically.
 *
 * COMPLEXITY: Time O(log n), Space O(1)
 *
 * Run: java Q013_ReverseNumber.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q013_ReverseNumber {
    static int reverse(int x) {
        int rev = 0;
        while (x != 0) {
            int d = x % 10;
            x /= 10;
            if (rev > Integer.MAX_VALUE / 10 || (rev == Integer.MAX_VALUE / 10 && d > 7)) return 0;
            if (rev < Integer.MIN_VALUE / 10 || (rev == Integer.MIN_VALUE / 10 && d < -8)) return 0;
            rev = rev * 10 + d;
        }
        return rev;
    }

    public static void main(String[] args) {
        check(reverse(123), 321);
        check(reverse(-123), -321);
        check(reverse(120), 21);
        check(reverse(1534236469), 0);
        check(reverse(-2147483412), -2143847412);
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
