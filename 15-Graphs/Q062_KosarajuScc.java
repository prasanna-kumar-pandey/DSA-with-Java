/*
 * Problem   : Kosaraju's Algorithm
 * Sheets    : Striver A2Z #382 (Step 15.6: Other Algorithms) · Love Babbar 450 #356 (Graph)
 * Practice  : https://takeuforward.org/graph/strongly-connected-components-kosarajus-algorithm-g-54/
 *
 * QUESTION
 * Count the strongly connected components of a directed graph (Kosaraju's algorithm).
 *
 * APPROACH
 * 1) DFS on the graph, pushing vertices by finish time. 2) Reverse all edges. 3) Pop vertices in decreasing finish time; each DFS on the reversed graph from an unvisited vertex discovers exactly one SCC.
 *
 * COMPLEXITY: Time O(V + E), Space O(V + E)
 *
 * Run: java Q062_KosarajuScc.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q062_KosarajuScc {
    static void order(int u, List<List<Integer>> g, boolean[] vis, Deque<Integer> st) {
        vis[u] = true;
        for (int v : g.get(u)) if (!vis[v]) order(v, g, vis, st);
        st.push(u);
    }

    static void collect(int u, List<List<Integer>> g, boolean[] vis, List<Integer> comp) {
        vis[u] = true;
        comp.add(u);
        for (int v : g.get(u)) if (!vis[v]) collect(v, g, vis, comp);
    }

    static List<List<Integer>> scc(int n, int[][] edges) {
        List<List<Integer>> g = graph(n, edges, true);
        int[][] rev = new int[edges.length][];
        for (int i = 0; i < edges.length; i++) rev[i] = new int[]{edges[i][1], edges[i][0]};
        List<List<Integer>> rg = graph(n, rev, true);
        Deque<Integer> st = new ArrayDeque<>();
        boolean[] vis = new boolean[n];
        for (int i = 0; i < n; i++) if (!vis[i]) order(i, g, vis, st);
        vis = new boolean[n];
        List<List<Integer>> comps = new ArrayList<>();
        while (!st.isEmpty()) {
            int u = st.pop();
            if (vis[u]) continue;
            List<Integer> comp = new ArrayList<>();
            collect(u, rg, vis, comp);
            Collections.sort(comp);
            comps.add(comp);
        }
        comps.sort(Comparator.comparing(l -> l.get(0)));
        return comps;
    }

    public static void main(String[] args) {
        check(scc(5, new int[][]{{1, 0}, {0, 2}, {2, 1}, {0, 3}, {3, 4}}), List.of(List.of(0, 1, 2), List.of(3), List.of(4)));
        check(scc(8, new int[][]{{0, 1}, {1, 2}, {2, 0}, {2, 3}, {3, 4}, {4, 5}, {5, 6}, {6, 4}, {6, 7}}).size(), 4);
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
