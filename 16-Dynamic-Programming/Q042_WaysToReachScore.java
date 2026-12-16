/*
 * Problem   : Count number of ways to reacha given score in a game
 * Sheets    : Love Babbar 450 #411 (Dynamic Programming)
 *
 * QUESTION
 * In a game a move scores 3, 5 or 10 points. Count the distinct combinations (order does not matter) that reach exactly n.
 *
 * APPROACH
 * Coin change (combinations): loop over the moves in the outer loop and scores in the inner loop: dp[s] += dp[s − move].
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q042_WaysToReachScore.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q042_WaysToReachScore {
    static long count(int n) {
        long[] dp = new long[n + 1];
        dp[0] = 1;
        for (int m : new int[]{3, 5, 10}) for (int s = m; s <= n; s++) dp[s] += dp[s - m];
        return dp[n];
    }

    public static void main(String[] args) {
        check(count(8), 1L);
        check(count(20), 4L);
        check(count(13), 2L);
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
