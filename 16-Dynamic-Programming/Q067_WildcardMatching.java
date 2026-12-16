/*
 * Problem   : Wildcard Matching | (DP-34)
 * Sheets    : Striver A2Z #416 (Step 16.5: DP on Strings) · Love Babbar 450 #85 (String)
 * Practice  : https://leetcode.com/problems/wildcard-matching/
 *
 * QUESTION
 * Match a string against a pattern where '?' matches any single character and '*' matches any sequence (including empty).
 *
 * APPROACH
 * dp[i][j] = does p[0..i) match s[0..j)? '*' → dp[i−1][j] (matches empty) or dp[i][j−1] (matches one more character). '?' or equal → dp[i−1][j−1]. A pattern prefix of only '*' matches the empty string.
 *
 * COMPLEXITY: Time O(n·m), Space O(m)
 *
 * Run: java Q067_WildcardMatching.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q067_WildcardMatching {
    static boolean isMatch(String s, String p) {
        int m = s.length();
        boolean[] prev = new boolean[m + 1];
        prev[0] = true;
        for (int i = 1; i <= p.length(); i++) {
            boolean[] cur = new boolean[m + 1];
            char pc = p.charAt(i - 1);
            cur[0] = pc == '*' && prev[0];
            for (int j = 1; j <= m; j++) {
                if (pc == '*') cur[j] = prev[j] || cur[j - 1];
                else if (pc == '?' || pc == s.charAt(j - 1)) cur[j] = prev[j - 1];
            }
            prev = cur;
        }
        return prev[m];
    }

    public static void main(String[] args) {
        check(isMatch("aa", "a"), false);
        check(isMatch("aa", "*"), true);
        check(isMatch("cb", "?a"), false);
        check(isMatch("adceb", "*a*b"), true);
        check(isMatch("acdcb", "a*c?b"), false);
        check(isMatch("baaabab", "ba*a?"), true);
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
