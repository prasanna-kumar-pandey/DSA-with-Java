/*
 * Problem   : Palindrome Partitioning – II|(DP-53)
 * Sheets    : Striver A2Z #435 (Step 16.8: MCM DP | Partition DP) · Love Babbar 450 #429 (Dynamic Programming)
 * Practice  : https://leetcode.com/problems/palindrome-partitioning-ii/
 *
 * QUESTION
 * Return the minimum number of cuts so every part of the string is a palindrome.
 *
 * APPROACH
 * Precompute isPal[i][j]. Front partition DP: cuts[i] = min over j ≤ i with isPal[j][i] of (j == 0 ? 0 : cuts[j−1] + 1).
 *
 * COMPLEXITY: Time O(n²), Space O(n²)
 *
 * Run: java Q084_PalindromePartitioningII.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q084_PalindromePartitioningII {
    static int minCut(String s) {
        int n = s.length();
        boolean[][] pal = new boolean[n][n];
        int[] cuts = new int[n];
        for (int i = 0; i < n; i++) {
            cuts[i] = i;
            for (int j = 0; j <= i; j++) {
                if (s.charAt(j) == s.charAt(i) && (i - j < 2 || pal[j + 1][i - 1])) {
                    pal[j][i] = true;
                    cuts[i] = j == 0 ? 0 : Math.min(cuts[i], cuts[j - 1] + 1);
                }
            }
        }
        return cuts[n - 1];
    }

    public static void main(String[] args) {
        check(minCut("aab"), 1);
        check(minCut("a"), 0);
        check(minCut("ababbbabbababa"), 3);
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
