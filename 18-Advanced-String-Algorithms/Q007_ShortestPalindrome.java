/*
 * Problem   : Shortest Palindrome
 * Sheets    : Striver A2Z #452 (Step 18.1: Hard Problems) · Love Babbar 450 #81 (String)
 * Practice  : https://leetcode.com/problems/shortest-palindrome/
 *
 * QUESTION
 * Add characters only in front of s to make the shortest palindrome (Love Babbar: the minimum number of characters to add in front).
 *
 * APPROACH
 * Find the longest palindromic prefix of s: it is the LPS value at the end of `s + "#" + reverse(s)`. Prepend the reverse of the remaining suffix.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q007_ShortestPalindrome.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q007_ShortestPalindrome {
    static int longestPalPrefix(String s) {
        String t = s + "#" + new StringBuilder(s).reverse();
        int[] lps = new int[t.length()];
        for (int i = 1, len = 0; i < t.length(); ) {
            if (t.charAt(i) == t.charAt(len)) lps[i++] = ++len;
            else if (len > 0) len = lps[len - 1];
            else lps[i++] = 0;
        }
        return lps[t.length() - 1];
    }

    static String shortestPalindrome(String s) {
        int k = longestPalPrefix(s);
        return new StringBuilder(s.substring(k)).reverse() + s;
    }

    static int minCharsToAdd(String s) { return s.length() - longestPalPrefix(s); }

    public static void main(String[] args) {
        check(shortestPalindrome("aacecaaa"), "aaacecaaa");
        check(shortestPalindrome("abcd"), "dcbabcd");
        check(shortestPalindrome(""), "");
        check(minCharsToAdd("ABC"), 2);
        check(minCharsToAdd("AACECAAAA"), 2);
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
