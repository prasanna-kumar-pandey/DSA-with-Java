/*
 * Problem   : Minimum Coins (DP – 20)
 * Sheets    : Striver A2Z #402 (Step 16.4: DP on Subsequences)
 * Practice  : https://leetcode.com/problems/coin-change/
 *
 * QUESTION
 * Return the fewest coins (unlimited supply of each denomination) that make amount, or -1.
 *
 * APPROACH
 * Unbounded knapsack for minimum count: dp[a] = min over coins c ≤ a of dp[a − c] + 1, iterating amounts upward.
 *
 * COMPLEXITY: Time O(n · amount), Space O(amount)
 *
 * Run: java Q039_CoinChangeMinCoins.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q039_CoinChangeMinCoins {
    static int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        for (int a = 1; a <= amount; a++)
            for (int c : coins) if (c <= a && dp[a - c] != Integer.MAX_VALUE) dp[a] = Math.min(dp[a], dp[a - c] + 1);
        return dp[amount] == Integer.MAX_VALUE ? -1 : dp[amount];
    }

    public static void main(String[] args) {
        check(coinChange(new int[]{1, 2, 5}, 11), 3);
        check(coinChange(new int[]{2}, 3), -1);
        check(coinChange(new int[]{1}, 0), 0);
        check(coinChange(new int[]{1, 3, 4}, 6), 2);                   // greedy would give 3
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
