/*
 * Problem   : Longest subsequence such that difference between adjacent is one
 * Sheets    : Love Babbar 450 #399 (Dynamic Programming)
 *
 * QUESTION
 * Find the longest subsequence in which adjacent elements differ by exactly one.
 *
 * APPROACH
 * dp[i] = longest such subsequence ending at i = 1 + max dp[j] over j < i with |a[i] − a[j]| = 1. (A HashMap value → best length gives O(n).)
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q024_LongestSubsequenceDiffOne.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q024_LongestSubsequenceDiffOne {
    static int longestSubsequence(int[] a) {
        Map<Integer, Integer> best = new HashMap<>();
        int ans = 0;
        for (int x : a) {
            int cur = 1 + Math.max(best.getOrDefault(x - 1, 0), best.getOrDefault(x + 1, 0));
            best.merge(x, cur, Math::max);
            ans = Math.max(ans, cur);
        }
        return ans;
    }

    public static void main(String[] args) {
        check(longestSubsequence(new int[]{10, 9, 4, 5, 4, 8, 6}), 3);
        check(longestSubsequence(new int[]{1, 2, 3, 2, 3, 7, 2, 1}), 7);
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
