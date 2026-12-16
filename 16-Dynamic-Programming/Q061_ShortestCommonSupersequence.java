/*
 * Problem   : Shortest Common Supersequence | (DP – 31)
 * Sheets    : Striver A2Z #413 (Step 16.5: DP on Strings)
 * Practice  : https://leetcode.com/problems/shortest-common-supersequence/
 *
 * QUESTION
 * Return a shortest string that has both a and b as subsequences.
 *
 * APPROACH
 * Build the LCS table and walk back: common characters are written once; otherwise write the character from the side you move away from. Its length is n + m − LCS.
 *
 * COMPLEXITY: Time O(n·m), Space O(n·m)
 *
 * Run: java Q061_ShortestCommonSupersequence.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q061_ShortestCommonSupersequence {
    static String shortestCommonSupersequence(String a, String b) {
        int n = a.length(), m = b.length();
        int[][] dp = new int[n + 1][m + 1];
        for (int i = 1; i <= n; i++) for (int j = 1; j <= m; j++)
            dp[i][j] = a.charAt(i - 1) == b.charAt(j - 1) ? dp[i - 1][j - 1] + 1 : Math.max(dp[i - 1][j], dp[i][j - 1]);
        StringBuilder sb = new StringBuilder();
        int i = n, j = m;
        while (i > 0 && j > 0) {
            if (a.charAt(i - 1) == b.charAt(j - 1)) { sb.append(a.charAt(i - 1)); i--; j--; }
            else if (dp[i - 1][j] > dp[i][j - 1]) sb.append(a.charAt(--i));
            else sb.append(b.charAt(--j));
        }
        while (i > 0) sb.append(a.charAt(--i));
        while (j > 0) sb.append(b.charAt(--j));
        return sb.reverse().toString();
    }

    static boolean isSubsequence(String s, String t) { int k = 0; for (char c : t.toCharArray()) if (k < s.length() && s.charAt(k) == c) k++; return k == s.length(); }

    public static void main(String[] args) {
        String r = shortestCommonSupersequence("abac", "cab");
        check(r.length(), 5);
        check(isSubsequence("abac", r) && isSubsequence("cab", r), true);
        check(shortestCommonSupersequence("brute", "groot").length(), 8);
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
