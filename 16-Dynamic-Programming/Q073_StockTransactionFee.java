/*
 * Problem   : Buy and Sell Stocks With Transaction Fee|(DP-40)
 * Sheets    : Striver A2Z #422 (Step 16.6: DP on Stocks)
 * Practice  : https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-transaction-fee/
 *
 * QUESTION
 * Unlimited transactions, each sale pays a fee.
 *
 * APPROACH
 * Stock II states with the fee subtracted on sale: free = max(free, hold + p − fee).
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q073_StockTransactionFee.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q073_StockTransactionFee {
    static int maxProfit(int[] p, int fee) {
        int hold = -p[0], free = 0;
        for (int i = 1; i < p.length; i++) {
            int nf = Math.max(free, hold + p[i] - fee);
            hold = Math.max(hold, free - p[i]);
            free = nf;
        }
        return free;
    }

    public static void main(String[] args) {
        check(maxProfit(new int[]{1, 3, 2, 8, 4, 9}, 2), 8);
        check(maxProfit(new int[]{1, 3, 7, 5, 10, 3}, 3), 6);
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
