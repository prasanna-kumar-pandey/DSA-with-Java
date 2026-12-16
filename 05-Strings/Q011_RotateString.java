/*
 * Problem   : check whether one string is a rotation of another
 * Sheets    : Striver A2Z #113 (Step 5.1: Basic and Easy String Problems) · Love Babbar 450 #51 (String)
 * Practice  : https://leetcode.com/problems/rotate-string/
 *
 * QUESTION
 * Return true if goal can be obtained from s by repeatedly moving the leftmost character to the end (i.e. goal is a rotation of s).
 *
 * APPROACH
 * Every rotation of s is a substring of s + s. So check equal lengths and (s + s).contains(goal).
 *
 * COMPLEXITY: Time O(n²) worst with contains (O(n) with KMP), Space O(n)
 *
 * Run: java Q011_RotateString.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q011_RotateString {
    static boolean rotateString(String s, String goal) {
        return s.length() == goal.length() && (s + s).contains(goal);
    }

    public static void main(String[] args) {
        check(rotateString("abcde", "cdeab"), true);
        check(rotateString("abcde", "abced"), false);
        check(rotateString("aa", "a"), false);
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
