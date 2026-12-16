/*
 * Problem   : Longest happy prefix
 * Sheets    : Striver A2Z #453 (Step 18.1: Hard Problems)
 * Practice  : https://leetcode.com/problems/longest-happy-prefix/
 *
 * QUESTION
 * Return the longest proper prefix of s that is also a suffix ("happy prefix").
 *
 * APPROACH
 * That is exactly lps[n − 1] of the KMP prefix function.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q008_LongestHappyPrefix.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q008_LongestHappyPrefix {
    static String longestPrefix(String s) {
        int[] lps = new int[s.length()];
        for (int i = 1, len = 0; i < s.length(); ) {
            if (s.charAt(i) == s.charAt(len)) lps[i++] = ++len;
            else if (len > 0) len = lps[len - 1];
            else lps[i++] = 0;
        }
        return s.substring(0, lps[s.length() - 1]);
    }

    public static void main(String[] args) {
        check(longestPrefix("level"), "l");
        check(longestPrefix("ababab"), "abab");
        check(longestPrefix("a"), "");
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
