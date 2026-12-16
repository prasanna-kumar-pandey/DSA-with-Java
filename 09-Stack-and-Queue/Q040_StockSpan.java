/*
 * Problem   : Stock span problem
 * Sheets    : Striver A2Z #217 (Step 9.3: Monotonic Stack/Queue Problems [VVV. Imp]) · Striver A2Z #224 (Step 9.4: Implementation Problems)
 * Practice  : https://leetcode.com/problems/online-stock-span/
 *
 * QUESTION
 * Online stock span: for each new price return how many consecutive days (including today) the price has been ≤ today's price.
 *
 * APPROACH
 * Keep a stack of (price, span). For a new price pop all entries with price ≤ today, adding their spans; push (price, total span).
 *
 * COMPLEXITY: Amortised O(1) per call, Space O(n)
 *
 * Run: java Q040_StockSpan.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q040_StockSpan {
    static class StockSpanner {
        private final Deque<int[]> st = new ArrayDeque<>();
        int next(int price) {
            int span = 1;
            while (!st.isEmpty() && st.peek()[0] <= price) span += st.pop()[1];
            st.push(new int[]{price, span});
            return span;
        }
    }

    public static void main(String[] args) {
        StockSpanner s = new StockSpanner();
        int[] prices = {100, 80, 60, 70, 60, 75, 85};
        int[] spans = new int[prices.length];
        for (int i = 0; i < prices.length; i++) spans[i] = s.next(prices[i]);
        check(spans, new int[]{1, 1, 1, 2, 1, 4, 6});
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
