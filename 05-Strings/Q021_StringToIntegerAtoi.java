/*
 * Problem   : Implement Atoi
 * Sheets    : Striver A2Z #118 (Step 5.2: Medium String Problems)
 * Practice  : https://leetcode.com/problems/string-to-integer-atoi/
 *
 * QUESTION
 * Implement atoi: skip leading spaces, read an optional sign, read digits until a non-digit, clamp to the 32-bit range, return 0 if there are no digits.
 *
 * APPROACH
 * Walk with an index through the four phases. Before adding a digit, check overflow against Integer.MAX_VALUE / 10 and clamp.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q021_StringToIntegerAtoi.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q021_StringToIntegerAtoi {
    static int myAtoi(String s) {
        int i = 0, n = s.length(), sign = 1;
        while (i < n && s.charAt(i) == ' ') i++;
        if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) sign = s.charAt(i++) == '-' ? -1 : 1;
        int res = 0;
        while (i < n && Character.isDigit(s.charAt(i))) {
            int d = s.charAt(i++) - '0';
            if (res > (Integer.MAX_VALUE - d) / 10) return sign == 1 ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            res = res * 10 + d;
        }
        return res * sign;
    }

    public static void main(String[] args) {
        check(myAtoi("42"), 42);
        check(myAtoi("   -042"), -42);
        check(myAtoi("1337c0d3"), 1337);
        check(myAtoi("0-1"), 0);
        check(myAtoi("words and 987"), 0);
        check(myAtoi("-91283472332"), Integer.MIN_VALUE);
        check(myAtoi("2147483648"), Integer.MAX_VALUE);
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
