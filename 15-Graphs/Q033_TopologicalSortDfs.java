/*
 * Problem   : Topo Sort
 * Sheets    : Striver A2Z #349 (Step 15.3: Topo Sort and Problems) · Love Babbar 450 #342 (Graph)
 * Practice  : https://takeuforward.org/data-structure/topological-sort-algorithm-dfs-g-21/
 *
 * QUESTION
 * Return a topological order of a DAG (for every edge u → v, u comes before v) using DFS.
 *
 * APPROACH
 * DFS; after all descendants of u are finished, push u onto a stack. Popping the stack gives a topological order.
 *
 * COMPLEXITY: Time O(V + E), Space O(V)
 *
 * Run: java Q033_TopologicalSortDfs.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q033_TopologicalSortDfs {
    static void dfs(int u, List<List<Integer>> g, boolean[] vis, Deque<Integer> st) {
        vis[u] = true;
        for (int v : g.get(u)) if (!vis[v]) dfs(v, g, vis, st);
        st.push(u);
    }

    static List<Integer> topoSort(int n, int[][] edges) {
        List<List<Integer>> g = graph(n, edges, true);
        boolean[] vis = new boolean[n];
        Deque<Integer> st = new ArrayDeque<>();
        for (int i = 0; i < n; i++) if (!vis[i]) dfs(i, g, vis, st);
        return new ArrayList<>(st);
    }

    static boolean valid(List<Integer> order, int[][] edges) {
        Map<Integer, Integer> pos = new HashMap<>();
        for (int i = 0; i < order.size(); i++) pos.put(order.get(i), i);
        for (int[] e : edges) if (pos.get(e[0]) > pos.get(e[1])) return false;
        return true;
    }

    public static void main(String[] args) {
        int[][] e = {{5, 0}, {5, 2}, {4, 0}, {4, 1}, {2, 3}, {3, 1}};
        List<Integer> order = topoSort(6, e);
        check(order, List.of(5, 4, 2, 3, 1, 0));
        check(valid(order, e), true);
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
