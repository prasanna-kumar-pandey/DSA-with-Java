/*
 * Problem   : Unbounded Knapsack (DP – 23)
 * Sheets    : Striver A2Z #405 (Step 16.4: DP on Subsequences) · Love Babbar 450 #415 (Dynamic Programming)
 * Practice  : https://takeuforward.org/data-structure/unbounded-knapsack-dp-23/
 *
 * QUESTION
 * Knapsack where every item may be taken any number of times.
 *
 * APPROACH
 * Same as 0/1 knapsack but iterate the capacity **upwards**, so dp[w − weight] may already include the same item.
 *
 * COMPLEXITY: Time O(n · W), Space O(W)
 *
 * Run: java Q045_UnboundedKnapsack.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q045_UnboundedKnapsack {
    static int unboundedKnapsack(int[] wt, int[] val, int cap) {
        int[] dp = new int[cap + 1];
        for (int i = 0; i < wt.length; i++)
            for (int w = wt[i]; w <= cap; w++) dp[w] = Math.max(dp[w], val[i] + dp[w - wt[i]]);
        return dp[cap];
    }

    public static void main(String[] args) {
        check(unboundedKnapsack(new int[]{2, 4, 6}, new int[]{5, 11, 13}, 10), 27);
        check(unboundedKnapsack(new int[]{1, 50}, new int[]{1, 30}, 100), 100);
        check(unboundedKnapsack(new int[]{1, 3, 4, 5}, new int[]{10, 40, 50, 70}, 8), 110);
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
