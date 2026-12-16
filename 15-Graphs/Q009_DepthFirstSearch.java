/*
 * Problem   : DFS
 * Sheets    : Striver A2Z #334 (Step 15.1: Learning) · Love Babbar 450 #332 (Graph)
 * Practice  : https://takeuforward.org/data-structure/depth-first-search-dfs/
 *
 * QUESTION
 * Return the DFS order of a graph starting from vertex 0 (neighbours in the given order), recursively and iteratively.
 *
 * APPROACH
 * Recursive: visit, then recurse into each unvisited neighbour. Iterative: a stack; push neighbours in reverse so the first neighbour is explored first.
 *
 * COMPLEXITY: Time O(V + E), Space O(V)
 *
 * Run: java Q009_DepthFirstSearch.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q009_DepthFirstSearch {
    static void dfs(int u, List<List<Integer>> g, boolean[] vis, List<Integer> out) {
        vis[u] = true;
        out.add(u);
        for (int v : g.get(u)) if (!vis[v]) dfs(v, g, vis, out);
    }

    static List<Integer> dfsIterative(List<List<Integer>> g, int src) {
        List<Integer> out = new ArrayList<>();
        boolean[] vis = new boolean[g.size()];
        Deque<Integer> st = new ArrayDeque<>(List.of(src));
        while (!st.isEmpty()) {
            int u = st.pop();
            if (vis[u]) continue;
            vis[u] = true;
            out.add(u);
            List<Integer> nb = g.get(u);
            for (int i = nb.size() - 1; i >= 0; i--) if (!vis[nb.get(i)]) st.push(nb.get(i));
        }
        return out;
    }

    public static void main(String[] args) {
        List<List<Integer>> g = graph(5, new int[][]{{0, 2}, {0, 3}, {0, 1}, {2, 4}}, false);
        List<Integer> r = new ArrayList<>();
        dfs(0, g, new boolean[5], r);
        check(r, List.of(0, 2, 4, 3, 1));
        check(dfsIterative(g, 0), List.of(0, 2, 4, 3, 1));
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
