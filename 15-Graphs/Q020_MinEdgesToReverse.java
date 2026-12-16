/*
 * Problem   : Minimum edges to reverse to make path from source to destination
 * Sheets    : Love Babbar 450 #366 (Graph)
 *
 * QUESTION
 * In a directed graph, find the minimum number of edges to reverse so that a path from src to dst exists (-1 if impossible even then).
 *
 * APPROACH
 * Add, for every edge u → v, a reverse edge v → u of weight 1 (the original has weight 0). The answer is the shortest path from src to dst, found with 0-1 BFS (deque: weight-0 edges to the front, weight-1 to the back).
 *
 * COMPLEXITY: Time O(V + E), Space O(V + E)
 *
 * Run: java Q020_MinEdgesToReverse.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q020_MinEdgesToReverse {
    static int minimumReversals(int n, int[][] edges, int src, int dst) {
        List<List<int[]>> g = new ArrayList<>();
        for (int i = 0; i < n; i++) g.add(new ArrayList<>());
        for (int[] e : edges) { g.get(e[0]).add(new int[]{e[1], 0}); g.get(e[1]).add(new int[]{e[0], 1}); }
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        Deque<Integer> dq = new ArrayDeque<>(List.of(src));
        while (!dq.isEmpty()) {
            int u = dq.pollFirst();
            for (int[] e : g.get(u)) {
                if (dist[u] + e[1] < dist[e[0]]) {
                    dist[e[0]] = dist[u] + e[1];
                    if (e[1] == 0) dq.offerFirst(e[0]); else dq.offerLast(e[0]);
                }
            }
        }
        return dist[dst] == Integer.MAX_VALUE ? -1 : dist[dst];
    }

    public static void main(String[] args) {
        int[][] e = {{0, 1}, {2, 1}, {2, 3}, {5, 1}, {4, 5}, {6, 4}, {6, 3}};
        check(minimumReversals(7, e, 0, 6), 2);
        check(minimumReversals(3, new int[][]{{0, 1}, {1, 2}}, 0, 2), 0);
        check(minimumReversals(3, new int[][]{{0, 1}}, 0, 2), -1);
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
