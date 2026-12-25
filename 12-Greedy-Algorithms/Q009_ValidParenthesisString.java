/*
 * Problem   : Valid Parenthesis Checker
 * Sheets    : Striver A2Z #262 (Step 12.1: Easy Problems)
 * Practice  : https://leetcode.com/problems/valid-parenthesis-string/
 *
 * QUESTION
 * A string has '(', ')' and '*', where '*' may be '(', ')' or empty. Is it a valid parentheses string?
 *
 * APPROACH
 * Track the range [lo, hi] of possible open counts. '(' → both +1; ')' → both −1; '*' → lo −1, hi +1. If hi < 0 fail; clamp lo at 0. Valid if lo == 0 at the end.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q009_ValidParenthesisString.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q009_ValidParenthesisString {
    static boolean checkValidString(String s) {
        int lo = 0, hi = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') { lo++; hi++; }
            else if (c == ')') { lo--; hi--; }
            else { lo--; hi++; }
            if (hi < 0) return false;
            lo = Math.max(lo, 0);
        }
        return lo == 0;
    }

    public static void main(String[] args) {
        check(checkValidString("()"), true);
        check(checkValidString("(*)"), true);
        check(checkValidString("(*))"), true);
        check(checkValidString("(((*)"), false);
        check(checkValidString("*)("), false);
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
