/*
 * Problem   : Distinct Subsequences| (DP-32)
 * Sheets    : Striver A2Z #414 (Step 16.5: DP on Strings)
 * Practice  : https://leetcode.com/problems/distinct-subsequences/
 *
 * QUESTION
 * Count the distinct subsequences of s that equal t.
 *
 * APPROACH
 * dp[j] = ways to form t[0..j). For each character of s, go j from m down to 1: if s[i] == t[j−1], dp[j] += dp[j−1].
 *
 * COMPLEXITY: Time O(n·m), Space O(m)
 *
 * Run: java Q063_DistinctSubsequences.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q063_DistinctSubsequences {
    static long numDistinct(String s, String t) {
        long[] dp = new long[t.length() + 1];
        dp[0] = 1;
        for (int i = 0; i < s.length(); i++)
            for (int j = t.length(); j >= 1; j--) if (s.charAt(i) == t.charAt(j - 1)) dp[j] += dp[j - 1];
        return dp[t.length()];
    }

    public static void main(String[] args) {
        check(numDistinct("rabbbit", "rabbit"), 3L);
        check(numDistinct("babgbag", "bag"), 5L);
        check(numDistinct("abc", "abcd"), 0L);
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
