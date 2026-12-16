/*
 * Problem   : Coin Change 2 (DP – 22)
 * Sheets    : Striver A2Z #404 (Step 16.4: DP on Subsequences) · Love Babbar 450 #379 (Dynamic Programming)
 * Practice  : https://leetcode.com/problems/coin-change-2/
 *
 * QUESTION
 * Count the combinations of coins (unlimited supply) that make amount (order does not matter).
 *
 * APPROACH
 * Loop coins in the outer loop and amounts upward in the inner loop: dp[a] += dp[a − c]. Coins outside means each combination is counted once (not each permutation).
 *
 * COMPLEXITY: Time O(n · amount), Space O(amount)
 *
 * Run: java Q043_CoinChangeWays.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q043_CoinChangeWays {
    static long change(int amount, int[] coins) {
        long[] dp = new long[amount + 1];
        dp[0] = 1;
        for (int c : coins) for (int a = c; a <= amount; a++) dp[a] += dp[a - c];
        return dp[amount];
    }

    public static void main(String[] args) {
        check(change(5, new int[]{1, 2, 5}), 4L);
        check(change(3, new int[]{2}), 0L);
        check(change(10, new int[]{2, 5, 3, 6}), 5L);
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
