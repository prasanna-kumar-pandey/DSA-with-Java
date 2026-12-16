/*
 * Problem   : Buy Maximum Stocks if i stocks can be bought on i-th day
 * Sheets    : Love Babbar 450 #227 (Greedy)
 *
 * QUESTION
 * On day i (1-based) the stock price is price[i] and at most i stocks can be bought. With k money, maximise the number of stocks bought.
 *
 * APPROACH
 * Sort the days by price and buy from the cheapest day: take min(limit, money / price) stocks there, then continue.
 *
 * COMPLEXITY: Time O(n log n), Space O(n)
 *
 * Run: java Q008_BuyMaximumStocks.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q008_BuyMaximumStocks {
    static long buyMaximumProducts(int[] price, long k) {
        Integer[] days = new Integer[price.length];
        for (int i = 0; i < days.length; i++) days[i] = i;
        Arrays.sort(days, Comparator.comparingInt(i -> price[i]));
        long bought = 0;
        for (int d : days) {
            long take = Math.min(d + 1, k / price[d]);
            bought += take;
            k -= take * price[d];
        }
        return bought;
    }

    public static void main(String[] args) {
        check(buyMaximumProducts(new int[]{10, 7, 19}, 45), 4L);
        check(buyMaximumProducts(new int[]{7, 10, 4}, 100), 6L);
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
