/*
 * Problem   : Count palindromic subsequence in given string
 * Sheets    : Striver A2Z #454 (Step 18.1: Hard Problems) · Love Babbar 450 #68 (String) · Love Babbar 450 #420 (Dynamic Programming)
 *
 * QUESTION
 * Count the palindromic subsequences of a string (subsequences at different index sets count separately), modulo 1e9+7.
 *
 * APPROACH
 * Interval DP: if s[i] == s[j], dp[i][j] = dp[i+1][j] + dp[i][j−1] + 1 (the two overlapping halves plus every inner palindrome wrapped by the pair, plus the pair itself); otherwise dp[i][j] = dp[i+1][j] + dp[i][j−1] − dp[i+1][j−1] (inclusion–exclusion).
 *
 * COMPLEXITY: Time O(n²), Space O(n²)
 *
 * Run: java Q009_CountPalindromicSubsequences.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q009_CountPalindromicSubsequences {
    static long countPS(String s) {
        int n = s.length();
        long mod = 1_000_000_007L;
        long[][] dp = new long[n][n];
        for (int i = n - 1; i >= 0; i--) {
            dp[i][i] = 1;
            for (int j = i + 1; j < n; j++) {
                if (s.charAt(i) == s.charAt(j)) dp[i][j] = (dp[i + 1][j] + dp[i][j - 1] + 1) % mod;
                else dp[i][j] = ((dp[i + 1][j] + dp[i][j - 1] - dp[i + 1][j - 1]) % mod + mod) % mod;
            }
        }
        return n == 0 ? 0 : dp[0][n - 1];
    }

    static long brute(String s) {
        long c = 0;
        for (int mask = 1; mask < (1 << s.length()); mask++) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < s.length(); i++) if ((mask >> i & 1) == 1) sb.append(s.charAt(i));
            if (sb.toString().contentEquals(new StringBuilder(sb).reverse())) c++;
        }
        return c;
    }

    public static void main(String[] args) {
        check(countPS("aab"), 4L);
        check(countPS("abcd"), 4L);
        check(countPS("abcb"), 6L);
        Random r = new Random(4);
        for (int t = 0; t < 100; t++) {
            StringBuilder sb = new StringBuilder();
            for (int i = 1 + r.nextInt(12); i > 0; i--) sb.append((char) ('a' + r.nextInt(3)));
            if (countPS(sb.toString()) != brute(sb.toString())) throw new AssertionError(sb);
        }
        System.out.println("  100 random strings match the 2^n brute force   [OK]");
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
