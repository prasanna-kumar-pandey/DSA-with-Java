/*
 * Problem   : Buy and Stock Sell IV |(DP-38)
 * Sheets    : Striver A2Z #420 (Step 16.6: DP on Stocks) · Love Babbar 450 #436 (Dynamic Programming)
 * Practice  : https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iv/
 *
 * QUESTION
 * At most k transactions: maximise profit.
 *
 * APPROACH
 * Generalise the previous states to arrays buy[1..k] and sell[1..k]: buy[t] = max(buy[t], sell[t−1] − p), sell[t] = max(sell[t], buy[t] + p).
 *
 * COMPLEXITY: Time O(n·k), Space O(k)
 *
 * Run: java Q071_StockIV.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q071_StockIV {
    static int maxProfit(int k, int[] p) {
        int[] buy = new int[k + 1], sell = new int[k + 1];
        Arrays.fill(buy, Integer.MIN_VALUE);
        for (int x : p)
            for (int t = 1; t <= k; t++) {
                buy[t] = Math.max(buy[t], sell[t - 1] - x);
                sell[t] = Math.max(sell[t], buy[t] + x);
            }
        return sell[k];
    }

    public static void main(String[] args) {
        check(maxProfit(2, new int[]{2, 4, 1}), 2);
        check(maxProfit(2, new int[]{3, 2, 6, 5, 0, 3}), 7);
        check(maxProfit(3, new int[]{12, 14, 17, 10, 14, 13, 12, 15}), 12);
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
