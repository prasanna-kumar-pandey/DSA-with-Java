/*
 * Problem   : Cheapest flights within k stops
 * Sheets    : Striver A2Z #362 (Step 15.4: Shortest Path Algorithms and Problems) · Love Babbar 450 #361 (Graph)
 * Practice  : https://leetcode.com/problems/cheapest-flights-within-k-stops/
 *
 * QUESTION
 * Find the cheapest price from src to dst using at most k stops (-1 if impossible).
 *
 * APPROACH
 * BFS by number of stops (or Bellman-Ford limited to k + 1 rounds): in each round relax all edges using the costs of the previous round only, so a path never uses more edges than allowed.
 *
 * COMPLEXITY: Time O(k · E), Space O(V)
 *
 * Run: java Q043_CheapestFlightsKStops.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q043_CheapestFlightsKStops {
    static int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        int[] cost = new int[n];
        Arrays.fill(cost, Integer.MAX_VALUE);
        cost[src] = 0;
        for (int round = 0; round <= k; round++) {
            int[] next = cost.clone();
            for (int[] f : flights) if (cost[f[0]] != Integer.MAX_VALUE && cost[f[0]] + f[2] < next[f[1]]) next[f[1]] = cost[f[0]] + f[2];
            cost = next;
        }
        return cost[dst] == Integer.MAX_VALUE ? -1 : cost[dst];
    }

    public static void main(String[] args) {
        int[][] f = {{0, 1, 100}, {1, 2, 100}, {2, 0, 100}, {1, 3, 600}, {2, 3, 200}};
        check(findCheapestPrice(4, f, 0, 3, 1), 700);
        int[][] g = {{0, 1, 100}, {1, 2, 100}, {0, 2, 500}};
        check(findCheapestPrice(3, g, 0, 2, 1), 200);
        check(findCheapestPrice(3, g, 0, 2, 0), 500);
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
