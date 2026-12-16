/*
 * Problem   : Longest Palindromic Subsequence | (DP-28)
 * Sheets    : Striver A2Z #410 (Step 16.5: DP on Strings) · Love Babbar 450 #419 (Dynamic Programming)
 * Practice  : https://leetcode.com/problems/longest-palindromic-subsequence/
 *
 * QUESTION
 * Return the length of the longest palindromic subsequence.
 *
 * APPROACH
 * LPS(s) = LCS(s, reverse(s)). (Or interval DP on [i, j].)
 *
 * COMPLEXITY: Time O(n²), Space O(n)
 *
 * Run: java Q055_LongestPalindromicSubsequence.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q055_LongestPalindromicSubsequence {
    static int lcs(String a, String b) {
        int[] prev = new int[b.length() + 1];
        for (int i = 1; i <= a.length(); i++) {
            int[] cur = new int[b.length() + 1];
            for (int j = 1; j <= b.length(); j++) cur[j] = a.charAt(i - 1) == b.charAt(j - 1) ? prev[j - 1] + 1 : Math.max(prev[j], cur[j - 1]);
            prev = cur;
        }
        return prev[b.length()];
    }

    static int longestPalindromeSubseq(String s) { return lcs(s, new StringBuilder(s).reverse().toString()); }

    public static void main(String[] args) {
        check(longestPalindromeSubseq("bbbab"), 4);
        check(longestPalindromeSubseq("cbbd"), 2);
        check(longestPalindromeSubseq("bbabcbcab"), 7);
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
