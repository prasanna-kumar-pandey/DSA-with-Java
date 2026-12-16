/*
 * Problem   : Connected Components | Logic Explanation
 * Sheets    : Striver A2Z #332 (Step 15.1: Learning)
 * Practice  : https://takeuforward.org/graph/connected-components-in-graphs/
 *
 * QUESTION
 * Count the connected components of an undirected graph (some vertices may be isolated).
 *
 * APPROACH
 * Loop over all vertices; each unvisited vertex starts a new component and a DFS marks everything reachable from it.
 *
 * COMPLEXITY: Time O(V + E), Space O(V)
 *
 * Run: java Q005_ConnectedComponents.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q005_ConnectedComponents {
    static void dfs(int u, List<List<Integer>> g, boolean[] vis) {
        vis[u] = true;
        for (int v : g.get(u)) if (!vis[v]) dfs(v, g, vis);
    }

    static int components(int n, int[][] edges) {
        List<List<Integer>> g = graph(n, edges, false);
        boolean[] vis = new boolean[n];
        int c = 0;
        for (int i = 0; i < n; i++) if (!vis[i]) { c++; dfs(i, g, vis); }
        return c;
    }

    public static void main(String[] args) {
        check(components(5, new int[][]{{0, 1}, {1, 2}, {3, 4}}), 2);
        check(components(6, new int[][]{{0, 1}}), 5);
        check(components(3, new int[][]{}), 3);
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
