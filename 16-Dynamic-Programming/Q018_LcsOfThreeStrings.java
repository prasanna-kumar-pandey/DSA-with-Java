/*
 * Problem   : LCS (Longest Common Subsequence) of three strings
 * Sheets    : Love Babbar 450 #396 (Dynamic Programming)
 *
 * QUESTION
 * Find the length of the longest common subsequence of three strings.
 *
 * APPROACH
 * 3-D extension of LCS: equal last characters → 1 + dp[i−1][j−1][k−1]; otherwise the maximum of dropping one character from any string.
 *
 * COMPLEXITY: Time O(n1·n2·n3), Space O(n1·n2·n3)
 *
 * Run: java Q018_LcsOfThreeStrings.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q018_LcsOfThreeStrings {
    static int lcsOf3(String a, String b, String c) {
        int n1 = a.length(), n2 = b.length(), n3 = c.length();
        int[][][] dp = new int[n1 + 1][n2 + 1][n3 + 1];
        for (int i = 1; i <= n1; i++) for (int j = 1; j <= n2; j++) for (int k = 1; k <= n3; k++) {
            if (a.charAt(i - 1) == b.charAt(j - 1) && b.charAt(j - 1) == c.charAt(k - 1)) dp[i][j][k] = dp[i - 1][j - 1][k - 1] + 1;
            else dp[i][j][k] = Math.max(dp[i - 1][j][k], Math.max(dp[i][j - 1][k], dp[i][j][k - 1]));
        }
        return dp[n1][n2][n3];
    }

    public static void main(String[] args) {
        check(lcsOf3("geeks", "geeksfor", "geeksforgeeks"), 5);
        check(lcsOf3("abcd1e2", "bc12ea", "bd1ea"), 3);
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
