/*
 * Problem   : 0/1 Knapsack (DP – 19)
 * Sheets    : Striver A2Z #401 (Step 16.4: DP on Subsequences) · Love Babbar 450 #380 (Dynamic Programming)
 * Practice  : https://takeuforward.org/data-structure/0-1-knapsack-dp-19/
 *
 * QUESTION
 * Items with weights and values, capacity W, each item at most once: maximise the value.
 *
 * APPROACH
 * dp[w] = best value with capacity w; for each item go w from W down to weight: dp[w] = max(dp[w], value + dp[w − weight]).
 *
 * COMPLEXITY: Time O(n · W), Space O(W)
 *
 * Run: java Q037_ZeroOneKnapsack.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q037_ZeroOneKnapsack {
    static int knapsack(int[] wt, int[] val, int cap) {
        int[] dp = new int[cap + 1];
        for (int i = 0; i < wt.length; i++)
            for (int w = cap; w >= wt[i]; w--) dp[w] = Math.max(dp[w], val[i] + dp[w - wt[i]]);
        return dp[cap];
    }

    public static void main(String[] args) {
        check(knapsack(new int[]{1, 2, 4, 5}, new int[]{5, 4, 8, 6}, 5), 13);
        check(knapsack(new int[]{4, 5, 1}, new int[]{1, 2, 3}, 4), 3);
        check(knapsack(new int[]{10, 20, 30}, new int[]{60, 100, 120}, 50), 220);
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
