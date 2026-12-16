/*
 * Problem   : Buy and Sell Stocks With Cooldown|(DP-39)
 * Sheets    : Striver A2Z #421 (Step 16.6: DP on Stocks)
 * Practice  : https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-cooldown/
 *
 * QUESTION
 * Unlimited transactions, but after selling you must wait one day before buying again.
 *
 * APPROACH
 * States: hold, sold (sold today), rest. hold = max(hold, rest − p); sold = hold + p; rest = max(rest, previous sold).
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q072_StockCooldown.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q072_StockCooldown {
    static int maxProfit(int[] p) {
        int hold = Integer.MIN_VALUE, sold = 0, rest = 0;
        for (int x : p) {
            int prevSold = sold;
            sold = hold == Integer.MIN_VALUE ? 0 : hold + x;
            hold = Math.max(hold, rest - x);
            rest = Math.max(rest, prevSold);
        }
        return Math.max(sold, rest);
    }

    public static void main(String[] args) {
        check(maxProfit(new int[]{1, 2, 3, 0, 2}), 3);
        check(maxProfit(new int[]{1}), 0);
        check(maxProfit(new int[]{4, 9, 0, 4, 10}), 11);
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
