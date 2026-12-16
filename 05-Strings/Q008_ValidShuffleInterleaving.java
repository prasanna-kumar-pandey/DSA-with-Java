/*
 * Problem   : Write a Program to check whether a string is a valid shuffle of two strings or not
 * Sheets    : Love Babbar 450 #52 (String) · Love Babbar 450 #437 (Dynamic Programming)
 *
 * QUESTION
 * Is string c a valid shuffle (interleaving) of a and b — i.e., formed from all characters of a and b keeping the relative order of each?
 *
 * APPROACH
 * Greedy matching fails when a and b share characters, so use DP: dp[i][j] = can c[0..i+j) be formed from a[0..i) and b[0..j). dp[i][j] = (dp[i−1][j] && a[i−1] == c[i+j−1]) || (dp[i][j−1] && b[j−1] == c[i+j−1]).
 *
 * COMPLEXITY: Time O(n·m), Space O(m)
 *
 * Run: java Q008_ValidShuffleInterleaving.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q008_ValidShuffleInterleaving {
    static boolean isInterleave(String a, String b, String c) {
        int n = a.length(), m = b.length();
        if (n + m != c.length()) return false;
        boolean[] dp = new boolean[m + 1];
        for (int i = 0; i <= n; i++)
            for (int j = 0; j <= m; j++) {
                if (i == 0 && j == 0) dp[j] = true;
                else {
                    boolean fromA = i > 0 && dp[j] && a.charAt(i - 1) == c.charAt(i + j - 1);
                    boolean fromB = j > 0 && dp[j - 1] && b.charAt(j - 1) == c.charAt(i + j - 1);
                    dp[j] = fromA || fromB;
                }
            }
        return dp[m];
    }

    public static void main(String[] args) {
        check(isInterleave("aabcc", "dbbca", "aadbbcbcac"), true);
        check(isInterleave("aabcc", "dbbca", "aadbbbaccc"), false);
        check(isInterleave("XY", "12", "1XY2"), true);
        check(isInterleave("XY", "12", "Y1X2"), false);
        check(isInterleave("", "", ""), true);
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
