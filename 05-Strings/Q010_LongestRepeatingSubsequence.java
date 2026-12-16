/*
 * Problem   : Find Longest Recurring Subsequence in String
 * Sheets    : Love Babbar 450 #55 (String) · Love Babbar 450 #393 (Dynamic Programming)
 *
 * QUESTION
 * Find the length of the longest subsequence that occurs twice in the string, where the two occurrences never use the same index for the same position.
 *
 * APPROACH
 * LCS of the string with itself, but characters may match only when i ≠ j.
 *
 * COMPLEXITY: Time O(n²), Space O(n)
 *
 * Run: java Q010_LongestRepeatingSubsequence.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q010_LongestRepeatingSubsequence {
    static int longestRepeatingSubsequence(String s) {
        int n = s.length();
        int[] prev = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            int[] cur = new int[n + 1];
            for (int j = 1; j <= n; j++)
                cur[j] = s.charAt(i - 1) == s.charAt(j - 1) && i != j ? prev[j - 1] + 1 : Math.max(prev[j], cur[j - 1]);
            prev = cur;
        }
        return prev[n];
    }

    public static void main(String[] args) {
        check(longestRepeatingSubsequence("axxzxy"), 2);
        check(longestRepeatingSubsequence("AABEBCDD"), 3);
        check(longestRepeatingSubsequence("abc"), 0);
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
