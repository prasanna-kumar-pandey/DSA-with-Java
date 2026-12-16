/*
 * Problem   : Minimum Window Subsequence
 * Sheets    : Striver A2Z #240 (Step 10.2: Hard Problems)
 * Practice  : https://leetcode.com/problems/minimum-window-subsequence/
 *
 * QUESTION
 * Return the shortest substring of s1 that contains s2 as a subsequence (leftmost if there are ties), or "".
 *
 * APPROACH
 * Scan forward matching s2 as a subsequence; when the whole of s2 is matched at end e, scan backwards from e to find the latest start that still contains s2 — that gives the shortest window ending at e. Continue scanning from start + 1.
 *
 * COMPLEXITY: Time O(|s1| · |s2|), Space O(1)
 *
 * Run: java Q012_MinimumWindowSubsequence.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q012_MinimumWindowSubsequence {
    static String minWindow(String s1, String s2) {
        int i = 0, bestStart = -1, bestLen = Integer.MAX_VALUE;
        while (i < s1.length()) {
            int j = 0;
            while (i < s1.length()) {
                if (s1.charAt(i) == s2.charAt(j) && ++j == s2.length()) break;
                i++;
            }
            if (i == s1.length()) break;
            int end = i;
            j = s2.length() - 1;
            while (j >= 0) { if (s1.charAt(i) == s2.charAt(j)) j--; i--; }
            int start = i + 1;
            if (end - start + 1 < bestLen) { bestLen = end - start + 1; bestStart = start; }
            i = start + 1;
        }
        return bestStart < 0 ? "" : s1.substring(bestStart, bestStart + bestLen);
    }

    public static void main(String[] args) {
        check(minWindow("abcdebdde", "bde"), "bcde");
        check(minWindow("jmeqksfrsdcmsiwvaovztaqenprpvnbstl", "u"), "");
        check(minWindow("geeksforgeeks", "eksrg"), "eksforg");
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
