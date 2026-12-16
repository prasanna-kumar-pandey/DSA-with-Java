/*
 * Problem   : Longest Common Subsequence | (DP – 25)
 * Sheets    : Striver A2Z #407 (Step 16.5: DP on Strings) · Love Babbar 450 #77 (String) · Love Babbar 450 #392 (Dynamic Programming) · Love Babbar 450 #395 (Dynamic Programming)
 * Practice  : https://leetcode.com/problems/longest-common-subsequence/
 *
 * QUESTION
 * Return the length of the longest common subsequence of two strings, using only two rows of memory (the space-optimised solution).
 *
 * APPROACH
 * dp[i][j] = dp[i−1][j−1] + 1 if a[i−1] == b[j−1], else max(dp[i−1][j], dp[i][j−1]). Only the previous row is needed.
 *
 * COMPLEXITY: Time O(n·m), Space O(m)
 *
 * Run: java Q049_LongestCommonSubsequence.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q049_LongestCommonSubsequence {
    static int lcs(String a, String b) {
        int[] prev = new int[b.length() + 1], cur = new int[b.length() + 1];
        for (int i = 1; i <= a.length(); i++) {
            for (int j = 1; j <= b.length(); j++)
                cur[j] = a.charAt(i - 1) == b.charAt(j - 1) ? prev[j - 1] + 1 : Math.max(prev[j], cur[j - 1]);
            int[] t = prev; prev = cur; cur = t;
        }
        return prev[b.length()];
    }

    public static void main(String[] args) {
        check(lcs("abcde", "ace"), 3);
        check(lcs("abc", "def"), 0);
        check(lcs("AGGTAB", "GXTXAYB"), 4);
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
