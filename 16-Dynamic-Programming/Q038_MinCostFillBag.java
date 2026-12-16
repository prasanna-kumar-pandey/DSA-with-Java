/*
 * Problem   : Minimum cost to fill given weight in a bag
 * Sheets    : Love Babbar 450 #408 (Dynamic Programming)
 *
 * QUESTION
 * cost[i] is the price of a packet weighing i + 1 kg (−1 = unavailable); packets are unlimited. Find the minimum cost to buy exactly W kg, or -1.
 *
 * APPROACH
 * Unbounded knapsack minimising cost: dp[w] = min over available packets of cost + dp[w − weight].
 *
 * COMPLEXITY: Time O(n·W), Space O(W)
 *
 * Run: java Q038_MinCostFillBag.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q038_MinCostFillBag {
    static int minimumCost(int[] cost, int w) {
        int inf = Integer.MAX_VALUE / 2;
        int[] dp = new int[w + 1];
        Arrays.fill(dp, inf);
        dp[0] = 0;
        for (int i = 0; i < cost.length; i++) {
            if (cost[i] == -1) continue;
            for (int x = i + 1; x <= w; x++) dp[x] = Math.min(dp[x], dp[x - i - 1] + cost[i]);
        }
        return dp[w] >= inf ? -1 : dp[w];
    }

    public static void main(String[] args) {
        check(minimumCost(new int[]{20, 10, 4, 50, 100}, 5), 14);
        check(minimumCost(new int[]{-1, -1, 4, 3, -1}, 5), -1);
        check(minimumCost(new int[]{-1, -1, 4, 5, -1}, 6), 8);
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
