/*
 * Problem   : Buy and Sell Stocks III|(DP-37)
 * Sheets    : Striver A2Z #419 (Step 16.6: DP on Stocks) · Love Babbar 450 #26 (Array) · Love Babbar 450 #426 (Dynamic Programming)
 * Practice  : https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iii/description/
 *
 * QUESTION
 * At most two transactions: maximise profit.
 *
 * APPROACH
 * Four states updated per day: buy1 = max(buy1, −p), sell1 = max(sell1, buy1 + p), buy2 = max(buy2, sell1 − p), sell2 = max(sell2, buy2 + p).
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q070_StockIII.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q070_StockIII {
    static int maxProfit(int[] p) {
        int b1 = Integer.MIN_VALUE, s1 = 0, b2 = Integer.MIN_VALUE, s2 = 0;
        for (int x : p) {
            b1 = Math.max(b1, -x);
            s1 = Math.max(s1, b1 + x);
            b2 = Math.max(b2, s1 - x);
            s2 = Math.max(s2, b2 + x);
        }
        return s2;
    }

    public static void main(String[] args) {
        check(maxProfit(new int[]{3, 3, 5, 0, 0, 3, 1, 4}), 6);
        check(maxProfit(new int[]{1, 2, 3, 4, 5}), 4);
        check(maxProfit(new int[]{10, 22, 5, 75, 65, 80}), 87);
        check(maxProfit(new int[]{2, 30, 15, 10, 8, 25, 80}), 100);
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
