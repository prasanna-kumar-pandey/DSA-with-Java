/*
 * Problem   : Optimal Strategy for a Game
 * Sheets    : Love Babbar 450 #427 (Dynamic Programming)
 *
 * QUESTION
 * Coins are in a row; two players alternately take a coin from either end, both playing optimally. Find the maximum amount the first player can guarantee.
 *
 * APPROACH
 * dp[i][j] = best the player to move can get from coins i..j = max(a[i] + min(dp[i+2][j], dp[i+1][j−1]), a[j] + min(dp[i+1][j−1], dp[i][j−2])) — the opponent then leaves us the worse option.
 *
 * COMPLEXITY: Time O(n²), Space O(n²)
 *
 * Run: java Q056_OptimalStrategyGame.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q056_OptimalStrategyGame {
    static long maximumAmount(int[] a) {
        int n = a.length;
        long[][] dp = new long[n][n];
        for (int len = 1; len <= n; len++)
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;
                long x = i + 2 <= j ? dp[i + 2][j] : 0, y = i + 1 <= j - 1 ? dp[i + 1][j - 1] : 0, z = i <= j - 2 ? dp[i][j - 2] : 0;
                dp[i][j] = Math.max(a[i] + Math.min(x, y), a[j] + Math.min(y, z));
            }
        return dp[0][n - 1];
    }

    public static void main(String[] args) {
        check(maximumAmount(new int[]{5, 3, 7, 10}), 15L);
        check(maximumAmount(new int[]{8, 15, 3, 7}), 22L);
        check(maximumAmount(new int[]{2, 2, 2, 2}), 4L);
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
