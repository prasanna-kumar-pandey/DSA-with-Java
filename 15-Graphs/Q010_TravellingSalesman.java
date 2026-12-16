/*
 * Problem   : Travelling Salesman Problem
 * Sheets    : Love Babbar 450 #352 (Graph)
 *
 * QUESTION
 * Find the minimum cost of a tour that starts at city 0, visits every city exactly once and returns to city 0.
 *
 * APPROACH
 * Held-Karp bitmask DP: dp[mask][v] = minimum cost to start at 0, visit exactly the cities in mask and end at v. Transition by adding an unvisited city. Answer = min over v of dp[all][v] + cost[v][0].
 *
 * COMPLEXITY: Time O(2^n · n²), Space O(2^n · n)
 *
 * Run: java Q010_TravellingSalesman.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q010_TravellingSalesman {
    static int tsp(int[][] c) {
        int n = c.length, full = 1 << n;
        int[][] dp = new int[full][n];
        for (int[] row : dp) Arrays.fill(row, Integer.MAX_VALUE / 2);
        dp[1][0] = 0;
        for (int mask = 1; mask < full; mask++)
            for (int v = 0; v < n; v++) {
                if ((mask >> v & 1) == 0 || dp[mask][v] >= Integer.MAX_VALUE / 2) continue;
                for (int u = 0; u < n; u++)
                    if ((mask >> u & 1) == 0) dp[mask | 1 << u][u] = Math.min(dp[mask | 1 << u][u], dp[mask][v] + c[v][u]);
            }
        int best = Integer.MAX_VALUE;
        for (int v = 1; v < n; v++) best = Math.min(best, dp[full - 1][v] + c[v][0]);
        return n == 1 ? 0 : best;
    }

    public static void main(String[] args) {
        check(tsp(new int[][]{{0, 10, 15, 20}, {10, 0, 35, 25}, {15, 35, 0, 30}, {20, 25, 30, 0}}), 80);
        check(tsp(new int[][]{{0, 111}, {112, 0}}), 223);
        check(tsp(new int[][]{{0, 1000, 5000}, {5000, 0, 1000}, {1000, 5000, 0}}), 3000);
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
