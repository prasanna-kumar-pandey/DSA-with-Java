/*
 * Problem   : Edit Distance | (DP-33)
 * Sheets    : Striver A2Z #415 (Step 16.5: DP on Strings) · Love Babbar 450 #60 (String) · Love Babbar 450 #385 (Dynamic Programming)
 * Practice  : https://leetcode.com/problems/edit-distance/
 *
 * QUESTION
 * Return the minimum number of insertions, deletions and replacements to convert word1 into word2.
 *
 * APPROACH
 * dp[i][j] for prefixes: equal characters → dp[i−1][j−1]; else 1 + min(insert dp[i][j−1], delete dp[i−1][j], replace dp[i−1][j−1]). Base: dp[i][0] = i, dp[0][j] = j.
 *
 * COMPLEXITY: Time O(n·m), Space O(m)
 *
 * Run: java Q065_EditDistance.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q065_EditDistance {
    static int minDistance(String a, String b) {
        int m = b.length();
        int[] prev = new int[m + 1];
        for (int j = 0; j <= m; j++) prev[j] = j;
        for (int i = 1; i <= a.length(); i++) {
            int[] cur = new int[m + 1];
            cur[0] = i;
            for (int j = 1; j <= m; j++)
                cur[j] = a.charAt(i - 1) == b.charAt(j - 1) ? prev[j - 1] : 1 + Math.min(prev[j - 1], Math.min(prev[j], cur[j - 1]));
            prev = cur;
        }
        return prev[m];
    }

    public static void main(String[] args) {
        check(minDistance("horse", "ros"), 3);
        check(minDistance("intention", "execution"), 5);
        check(minDistance("geek", "gesek"), 1);
        check(minDistance("", "abc"), 3);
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
