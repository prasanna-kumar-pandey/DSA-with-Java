/*
 * Problem   : Longest Palindromic Substring[Do it without DP]
 * Sheets    : Striver A2Z #120 (Step 5.2: Medium String Problems) · Love Babbar 450 #54 (String) · Love Babbar 450 #421 (Dynamic Programming)
 * Practice  : https://leetcode.com/problems/longest-palindromic-substring/
 *
 * QUESTION
 * Return the longest palindromic substring of s.
 *
 * APPROACH
 * Expand around every centre: each index (odd length) and each gap between two indexes (even length). Expand while the characters on both sides match and keep the longest. No DP table needed. (Manacher's algorithm does it in O(n) — see Step 18.)
 *
 * COMPLEXITY: Time O(n²), Space O(1)
 *
 * Run: java Q025_LongestPalindromicSubstring.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q025_LongestPalindromicSubstring {
    static String longestPalindrome(String s) {
        int bestL = 0, bestLen = 0;
        for (int c = 0; c < s.length(); c++) {
            for (int[] lr : new int[][]{{c, c}, {c, c + 1}}) {
                int l = lr[0], r = lr[1];
                while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) { l--; r++; }
                if (r - l - 1 > bestLen) { bestLen = r - l - 1; bestL = l + 1; }
            }
        }
        return s.substring(bestL, bestL + bestLen);
    }

    public static void main(String[] args) {
        check(longestPalindrome("babad"), "bab");
        check(longestPalindrome("cbbd"), "bb");
        check(longestPalindrome("forgeeksskeegfor"), "geeksskeeg");
        check(longestPalindrome("a"), "a");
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
