/*
 * Problem   : Longest Common Substring | (DP – 27)
 * Sheets    : Striver A2Z #409 (Step 16.5: DP on Strings) · Love Babbar 450 #410 (Dynamic Programming)
 * Practice  : https://takeuforward.org/data-structure/longest-common-substring-dp-27/
 *
 * QUESTION
 * Return the length of the longest common substring (contiguous) of two strings.
 *
 * APPROACH
 * dp[i][j] = dp[i−1][j−1] + 1 when the characters match, else 0 (the run breaks). Track the maximum.
 *
 * COMPLEXITY: Time O(n·m), Space O(m)
 *
 * Run: java Q053_LongestCommonSubstring.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q053_LongestCommonSubstring {
    static int longestCommonSubstring(String a, String b) {
        int[] prev = new int[b.length() + 1];
        int best = 0;
        for (int i = 1; i <= a.length(); i++) {
            int[] cur = new int[b.length() + 1];
            for (int j = 1; j <= b.length(); j++)
                if (a.charAt(i - 1) == b.charAt(j - 1)) { cur[j] = prev[j - 1] + 1; best = Math.max(best, cur[j]); }
            prev = cur;
        }
        return best;
    }

    public static void main(String[] args) {
        check(longestCommonSubstring("ABCDGH", "ACDGHR"), 4);
        check(longestCommonSubstring("abc", "acb"), 1);
        check(longestCommonSubstring("zxabcdezy", "yzabcdezx"), 6);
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
