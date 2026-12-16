/*
 * Problem   : Best Time to Buy and Sell Stock |(DP-35)
 * Sheets    : Striver A2Z #417 (Step 16.6: DP on Stocks)
 * Practice  : https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
 *
 * QUESTION
 * Best time to buy and sell a stock with one transaction (DP view).
 *
 * APPROACH
 * The profit selling on day i is price[i] − min(prices before i); keep the running minimum (a one-state DP).
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q068_StockI.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q068_StockI {
    static int maxProfit(int[] p) {
        int min = p[0], best = 0;
        for (int x : p) { best = Math.max(best, x - min); min = Math.min(min, x); }
        return best;
    }

    public static void main(String[] args) {
        check(maxProfit(new int[]{7, 1, 5, 3, 6, 4}), 5);
        check(maxProfit(new int[]{7, 6, 4, 3, 1}), 0);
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
