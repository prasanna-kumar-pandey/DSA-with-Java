/*
 * Problem   : Rod Cutting Problem | (DP – 24)
 * Sheets    : Striver A2Z #406 (Step 16.4: DP on Subsequences)
 * Practice  : https://takeuforward.org/data-structure/rod-cutting-problem-dp-24/
 *
 * QUESTION
 * price[i] is the price of a rod piece of length i + 1. Cut a rod of length n to maximise the total price.
 *
 * APPROACH
 * Unbounded knapsack where piece length = weight and price = value, capacity n.
 *
 * COMPLEXITY: Time O(n²), Space O(n)
 *
 * Run: java Q047_RodCutting.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q047_RodCutting {
    static int cutRod(int[] price) {
        int n = price.length;
        int[] dp = new int[n + 1];
        for (int len = 1; len <= n; len++)
            for (int cap = len; cap <= n; cap++) dp[cap] = Math.max(dp[cap], price[len - 1] + dp[cap - len]);
        return dp[n];
    }

    public static void main(String[] args) {
        check(cutRod(new int[]{1, 5, 8, 9, 10, 17, 17, 20}), 22);
        check(cutRod(new int[]{3, 5, 8, 9, 10, 17, 17, 20}), 24);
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
