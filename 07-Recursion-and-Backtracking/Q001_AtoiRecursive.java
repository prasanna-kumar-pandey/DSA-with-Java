/*
 * Problem   : Recursive Implementation of atoi()
 * Sheets    : Striver A2Z #154 (Step 7.1: Get a Strong Hold)
 * Practice  : https://leetcode.com/problems/string-to-integer-atoi/
 *
 * QUESTION
 * Implement atoi (string to 32-bit integer with leading spaces, an optional sign, digits until a non-digit, and clamping) using recursion for the digit-reading part.
 *
 * APPROACH
 * Skip spaces and read the sign iteratively, then call parse(i, acc): if s[i] is not a digit return acc; otherwise acc = acc·10 + digit, clamp as soon as it passes the int range, and recurse on i + 1.
 *
 * COMPLEXITY: Time O(n), Space O(n) recursion
 *
 * Run: java Q001_AtoiRecursive.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q001_AtoiRecursive {
    static long parse(String s, int i, long acc, int sign) {
        if (i == s.length() || !Character.isDigit(s.charAt(i))) return acc * sign;
        acc = acc * 10 + (s.charAt(i) - '0');
        if (acc * sign > Integer.MAX_VALUE) return Integer.MAX_VALUE;
        if (acc * sign < Integer.MIN_VALUE) return Integer.MIN_VALUE;
        return parse(s, i + 1, acc, sign);
    }

    static int myAtoi(String s) {
        int i = 0, sign = 1;
        while (i < s.length() && s.charAt(i) == ' ') i++;
        if (i < s.length() && (s.charAt(i) == '-' || s.charAt(i) == '+')) sign = s.charAt(i++) == '-' ? -1 : 1;
        return (int) parse(s, i, 0, sign);
    }

    public static void main(String[] args) {
        check(myAtoi("42"), 42);
        check(myAtoi("   -042"), -42);
        check(myAtoi("1337c0d3"), 1337);
        check(myAtoi("-91283472332"), -2147483648);
        check(myAtoi("abc"), 0);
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
