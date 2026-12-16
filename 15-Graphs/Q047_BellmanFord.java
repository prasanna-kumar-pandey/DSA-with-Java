/*
 * Problem   : Bellman Ford Algorithm
 * Sheets    : Striver A2Z #366 (Step 15.4: Shortest Path Algorithms and Problems) · Love Babbar 450 #350 (Graph) · Love Babbar 450 #358 (Graph)
 * Practice  : https://takeuforward.org/data-structure/bellman-ford-algorithm-g-41/
 *
 * QUESTION
 * Shortest distances from a source with possibly negative edge weights; detect a negative cycle (then return [-1]).
 *
 * APPROACH
 * Relax every edge V − 1 times (a shortest path has at most V − 1 edges). If a V-th round still improves a distance, a negative cycle is reachable.
 *
 * COMPLEXITY: Time O(V · E), Space O(V)
 *
 * Run: java Q047_BellmanFord.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q047_BellmanFord {
    static final int INF = 100_000_000;

    static int[] bellmanFord(int n, int[][] edges, int src) {
        int[] d = new int[n];
        Arrays.fill(d, INF);
        d[src] = 0;
        for (int i = 0; i < n - 1; i++)
            for (int[] e : edges) if (d[e[0]] != INF && d[e[0]] + e[2] < d[e[1]]) d[e[1]] = d[e[0]] + e[2];
        for (int[] e : edges) if (d[e[0]] != INF && d[e[0]] + e[2] < d[e[1]]) return new int[]{-1};
        return d;
    }

    public static void main(String[] args) {
        check(bellmanFord(6, new int[][]{{3, 2, 6}, {5, 3, 1}, {0, 1, 5}, {1, 5, -3}, {1, 2, -2}, {3, 4, -2}, {2, 4, 3}}, 0), new int[]{0, 5, 3, 3, 1, 2});
        check(bellmanFord(2, new int[][]{{0, 1, 9}}, 0), new int[]{0, 9});
        check(bellmanFord(3, new int[][]{{0, 1, 1}, {1, 2, -1}, {2, 0, -1}}, 0), new int[]{-1});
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
