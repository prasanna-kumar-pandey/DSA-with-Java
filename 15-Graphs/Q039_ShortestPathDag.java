/*
 * Problem   : Shortest Path in DAG
 * Sheets    : Striver A2Z #357 (Step 15.4: Shortest Path Algorithms and Problems) · Love Babbar 450 #359 (Graph)
 * Practice  : https://takeuforward.org/data-structure/shortest-path-in-directed-acyclic-graph-topological-sort-g-27/
 *
 * QUESTION
 * Shortest distances from source 0 in a weighted DAG (-1 if unreachable); and (Love Babbar) the longest path from a source in a DAG.
 *
 * APPROACH
 * Process vertices in topological order and relax their outgoing edges — every vertex is final when processed, so negative weights are fine. For the longest path, relax with max instead of min.
 *
 * COMPLEXITY: Time O(V + E), Space O(V)
 *
 * Run: java Q039_ShortestPathDag.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q039_ShortestPathDag {
    static long[] dagPaths(int n, int[][] edges, int src, boolean longest) {
        List<List<int[]>> g = weightedGraph(n, edges, true);
        int[] indeg = new int[n];
        for (int[] e : edges) indeg[e[1]]++;
        Deque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) if (indeg[i] == 0) q.offer(i);
        long none = longest ? Long.MIN_VALUE : Long.MAX_VALUE;
        long[] d = new long[n];
        Arrays.fill(d, none);
        d[src] = 0;
        while (!q.isEmpty()) {
            int u = q.poll();
            for (int[] e : g.get(u)) {
                if (d[u] != none) {
                    long cand = d[u] + e[1];
                    if (longest ? cand > d[e[0]] : cand < d[e[0]]) d[e[0]] = cand;
                }
                if (--indeg[e[0]] == 0) q.offer(e[0]);
            }
        }
        for (int i = 0; i < n; i++) if (d[i] == none) d[i] = longest ? Long.MIN_VALUE : -1;
        return d;
    }

    public static void main(String[] args) {
        int[][] e = {{0, 1, 2}, {0, 4, 1}, {4, 5, 4}, {4, 2, 2}, {1, 2, 3}, {2, 3, 6}, {5, 3, 1}};
        check(dagPaths(6, e, 0, false), new long[]{0, 2, 3, 6, 1, 5});
        int[][] f = {{0, 1, 5}, {0, 2, 3}, {1, 3, 6}, {1, 2, 2}, {2, 4, 4}, {2, 5, 2}, {2, 3, 7}, {3, 5, 1}, {3, 4, -1}, {4, 5, -2}};
        check(dagPaths(6, f, 1, true), new long[]{Long.MIN_VALUE, 0, 2, 9, 8, 10});
    }
    // ===== graph helpers: adjacency lists from an edge list =====
    static List<List<Integer>> graph(int n, int[][] edges, boolean directed) {
        List<List<Integer>> g = new ArrayList<>();
        for (int i = 0; i < n; i++) g.add(new ArrayList<>());
        for (int[] e : edges) { g.get(e[0]).add(e[1]); if (!directed) g.get(e[1]).add(e[0]); }
        return g;
    }
    static List<List<int[]>> weightedGraph(int n, int[][] edges, boolean directed) {   // edge = {u, v, weight}
        List<List<int[]>> g = new ArrayList<>();
        for (int i = 0; i < n; i++) g.add(new ArrayList<>());
        for (int[] e : edges) { g.get(e[0]).add(new int[]{e[1], e[2]}); if (!directed) g.get(e[1]).add(new int[]{e[0], e[2]}); }
        return g;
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
