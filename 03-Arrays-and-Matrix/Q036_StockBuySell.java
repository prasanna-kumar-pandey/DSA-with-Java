/*
 * Problem   : Stock Buy and Sell
 * Sheets    : Striver A2Z #57 (Step 3.2: Medium) · Love Babbar 450 #17 (Array)
 * Practice  : https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
 *
 * QUESTION
 * prices[i] is a stock's price on day i. Buy on one day and sell on a later day; return the maximum profit (0 if no profit is possible).
 *
 * APPROACH
 * Scan left to right keeping the minimum price so far; the best profit for selling today is price - minSoFar.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q036_StockBuySell.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q036_StockBuySell {
    static int maxProfit(int[] p) {
        int min = Integer.MAX_VALUE, best = 0;
        for (int x : p) {
            min = Math.min(min, x);
            best = Math.max(best, x - min);
        }
        return best;
    }

    public static void main(String[] args) {
        check(maxProfit(new int[]{7, 1, 5, 3, 6, 4}), 5);
        check(maxProfit(new int[]{7, 6, 4, 3, 1}), 0);
        check(maxProfit(new int[]{2, 4, 1}), 2);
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
