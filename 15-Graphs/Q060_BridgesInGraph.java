/*
 * Problem   : Bridges in Graph
 * Sheets    : Striver A2Z #380 (Step 15.6: Other Algorithms) · Love Babbar 450 #355 (Graph)
 * Practice  : https://leetcode.com/problems/critical-connections-in-a-network/discuss/382385/find-bridges-in-a-graph
 *
 * QUESTION
 * Find all bridges (critical connections): edges whose removal disconnects the graph.
 *
 * APPROACH
 * Tarjan: DFS assigning discovery times tin[u] and low[u] = smallest discovery time reachable from u's subtree using at most one back edge. Edge (u, v) with v a child is a bridge iff low[v] > tin[u].
 *
 * COMPLEXITY: Time O(V + E), Space O(V)
 *
 * Run: java Q060_BridgesInGraph.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q060_BridgesInGraph {
    static int timer;

    static void dfs(int u, int parent, List<List<Integer>> g, int[] tin, int[] low, List<List<Integer>> out) {
        tin[u] = low[u] = ++timer;
        for (int v : g.get(u)) {
            if (v == parent) continue;
            if (tin[v] == 0) {
                dfs(v, u, g, tin, low, out);
                low[u] = Math.min(low[u], low[v]);
                if (low[v] > tin[u]) out.add(List.of(Math.min(u, v), Math.max(u, v)));
            } else low[u] = Math.min(low[u], tin[v]);
        }
    }

    static List<List<Integer>> criticalConnections(int n, int[][] edges) {
        List<List<Integer>> g = graph(n, edges, false), out = new ArrayList<>();
        int[] tin = new int[n], low = new int[n];
        timer = 0;
        for (int i = 0; i < n; i++) if (tin[i] == 0) dfs(i, -1, g, tin, low, out);
        out.sort(Comparator.comparing((List<Integer> l) -> l.get(0)).thenComparing(l -> l.get(1)));
        return out;
    }

    public static void main(String[] args) {
        check(criticalConnections(4, new int[][]{{0, 1}, {1, 2}, {2, 0}, {1, 3}}), List.of(List.of(1, 3)));
        check(criticalConnections(5, new int[][]{{0, 1}, {1, 2}, {0, 2}, {2, 3}, {3, 4}}), List.of(List.of(2, 3), List.of(3, 4)));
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
